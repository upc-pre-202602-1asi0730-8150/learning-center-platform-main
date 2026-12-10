package com.electromove.charging.platform.u202113310.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202113310.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202113310.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202113310.shared.domain.exceptions.DomainValidationException;
import com.electromove.charging.platform.u202113310.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.regex.Pattern;

/**
 * Aggregate root that represents the request of an electric vehicle to charge at a station.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Getter
public class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {

    private static final Pattern PLATE_PATTERN = Pattern.compile("[A-Z]{3}[0-9]{3}");

    private final Long id;
    private final Long stationId;
    private final String vehiclePlate;
    private final Energy requestedEnergy;
    private final SessionStatus sessionStatus;
    private final LocalDateTime requestedAt;

    private ChargingSession(Long id, Long stationId, String vehiclePlate, Energy requestedEnergy,
                            SessionStatus sessionStatus, LocalDateTime requestedAt) {
        this.id = id;
        this.stationId = stationId;
        this.vehiclePlate = vehiclePlate;
        this.requestedEnergy = requestedEnergy;
        this.sessionStatus = sessionStatus;
        this.requestedAt = requestedAt;
    }

    /**
     * Creates a new pending session after validating the invariants of the data.
     *
     * @param stationId       the positive id of the station
     * @param vehiclePlate    three uppercase letters followed by three digits
     * @param requestedEnergy the requested energy, greater than zero
     * @param requestedAt     the request timestamp, not after the current time of the clock
     * @param clock           the clock (America/Lima) used to reject future timestamps
     * @return the new session with status {@link SessionStatus#PENDING}
     */
    public static ChargingSession create(Long stationId, String vehiclePlate, Energy requestedEnergy,
                                         LocalDateTime requestedAt, Clock clock) {
        if (stationId == null || stationId <= 0) {
            throw new DomainValidationException("error.session.station-id.invalid");
        }
        if (vehiclePlate == null || !PLATE_PATTERN.matcher(vehiclePlate).matches()) {
            throw new DomainValidationException("error.session.plate.invalid");
        }
        if (requestedEnergy == null || !requestedEnergy.isPositive()) {
            throw new DomainValidationException("error.session.energy.not-positive");
        }
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(clock))) {
            throw new DomainValidationException("error.session.requested-at.invalid");
        }
        return new ChargingSession(null, stationId, vehiclePlate, requestedEnergy,
                SessionStatus.PENDING, requestedAt);
    }

    /**
     * Rebuilds a session from persisted state.
     *
     * @param id              the identifier
     * @param stationId       the station id
     * @param vehiclePlate    the vehicle plate
     * @param requestedEnergy the requested energy
     * @param sessionStatus   the status
     * @param requestedAt     the request timestamp
     * @return the session
     */
    public static ChargingSession restore(Long id, Long stationId, String vehiclePlate, Energy requestedEnergy,
                                          SessionStatus sessionStatus, LocalDateTime requestedAt) {
        return new ChargingSession(id, stationId, vehiclePlate, requestedEnergy, sessionStatus, requestedAt);
    }

    /**
     * Registers the {@link ChargingSessionCreatedEvent}. It must be called once the session has a
     * generated id, so the event can carry it.
     */
    public void markAsCreated() {
        registerDomainEvent(new ChargingSessionCreatedEvent(stationId, id, requestedEnergy, requestedAt));
    }
}
