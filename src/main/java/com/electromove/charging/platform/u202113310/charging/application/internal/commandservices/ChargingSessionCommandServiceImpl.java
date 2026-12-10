package com.electromove.charging.platform.u202113310.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202113310.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202113310.charging.application.commands.RegisterChargingSessionCommand;
import com.electromove.charging.platform.u202113310.charging.domain.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202113310.charging.domain.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202113310.charging.domain.exceptions.StationUnavailableException;
import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202113310.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202113310.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202113310.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202113310.shared.application.result.Result;
import com.electromove.charging.platform.u202113310.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.time.Clock;

/**
 * Implementation of {@link ChargingSessionCommandService}.
 *
 * <p>The whole registration (session insert, event handling and station update) runs in a single
 * transaction. Because failures are returned as {@link Result} values instead of being thrown, the
 * transaction is explicitly marked as rollback-only before returning them.</p>
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Service
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {

    private final ChargingStationRepository chargingStationRepository;
    private final ChargingSessionRepository chargingSessionRepository;
    private final DomainEventPublisher domainEventPublisher;
    private final Clock clock;

    /**
     * Creates the service.
     *
     * @param chargingStationRepository the station repository
     * @param chargingSessionRepository the session repository
     * @param domainEventPublisher      the shared domain event publisher
     * @param clock                     the application clock (America/Lima)
     */
    public ChargingSessionCommandServiceImpl(ChargingStationRepository chargingStationRepository,
                                             ChargingSessionRepository chargingSessionRepository,
                                             DomainEventPublisher domainEventPublisher,
                                             Clock clock) {
        this.chargingStationRepository = chargingStationRepository;
        this.chargingSessionRepository = chargingSessionRepository;
        this.domainEventPublisher = domainEventPublisher;
        this.clock = clock;
    }

    @Override
    @Transactional
    public Result<ChargingSession, ApplicationError> handle(RegisterChargingSessionCommand command) {
        // 400: invalid data (thrown as DomainValidationException, nothing has been written yet)
        var session = ChargingSession.create(command.stationId(), command.vehiclePlate(),
                command.requestedEnergy(), command.requestedAt(), clock);
        try {
            // 404: station not found
            var station = chargingStationRepository.findById(command.stationId()).orElse(null);
            if (station == null) {
                return failure(ApplicationError.notFound("error.station.not-found"));
            }
            // 409 unavailable, 422 unit mismatch, 422 insufficient energy
            station.ensureCanServe(command.requestedEnergy());

            var saved = chargingSessionRepository.save(session);
            saved.markAsCreated();
            domainEventPublisher.publishAndClearEvents(saved);
            return Result.success(saved);
        } catch (StationUnavailableException ex) {
            return failure(ApplicationError.conflict(ex.getMessageKey()));
        } catch (EnergyUnitMismatchException | InsufficientEnergyException ex) {
            return failure(ApplicationError.businessRuleViolation(ex.getMessageKey()));
        } catch (OptimisticLockingFailureException ex) {
            return failure(ApplicationError.conflict("error.station.unavailable"));
        }
    }

    private Result<ChargingSession, ApplicationError> failure(ApplicationError error) {
        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        return Result.failure(error);
    }
}
