package com.electromove.charging.platform.u202113310.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202113310.charging.application.commandservices.ChargingStationCommandService;
import com.electromove.charging.platform.u202113310.charging.application.commands.AssignSessionToStationCommand;
import com.electromove.charging.platform.u202113310.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202113310.charging.domain.exceptions.StationUnavailableException;
import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202113310.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.EnergyUnit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Implementation of {@link ChargingStationCommandService}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Service
@Slf4j
public class ChargingStationCommandServiceImpl implements ChargingStationCommandService {

    private final ChargingStationRepository chargingStationRepository;

    /**
     * Creates the service.
     *
     * @param chargingStationRepository the station repository
     */
    public ChargingStationCommandServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @Override
    @Transactional
    public void handle(SeedChargingStationsCommand command) {
        if (chargingStationRepository.count() > 0) {
            log.info("Charging stations already exist, seeding skipped");
            return;
        }
        chargingStationRepository.save(ChargingStation.register(
                "EM-200001", "LIM01", new Energy(new BigDecimal("80"), EnergyUnit.KWH)));
        chargingStationRepository.save(ChargingStation.register(
                "EM-200002", "LIM02", new Energy(new BigDecimal("120000"), EnergyUnit.WH)));
        chargingStationRepository.save(ChargingStation.register(
                "EM-200003", "LIM03", new Energy(BigDecimal.ZERO, EnergyUnit.KWH)));
        chargingStationRepository.save(ChargingStation.register(
                "EM-200004", "LIM04", new Energy(new BigDecimal("65.5"), EnergyUnit.KWH)));
        log.info("Charging stations seeded");
    }

    @Override
    @Transactional
    public void handle(AssignSessionToStationCommand command) {
        var station = chargingStationRepository.findById(command.stationId())
                .orElseThrow(StationUnavailableException::new);
        if (station.hasAlreadyProcessed(command.sessionId())) {
            return;
        }
        station.assignSession(command.sessionId(), command.requestedEnergy());
        chargingStationRepository.save(station);
    }
}
