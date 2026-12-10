package com.electromove.charging.platform.u202113310.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202113310.charging.application.commandservices.ChargingStationCommandService;
import com.electromove.charging.platform.u202113310.charging.application.commands.SeedChargingStationsCommand;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Seeds the initial charging stations when the application is ready.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Service
@Slf4j
public class ApplicationReadyEventHandler {

    private final ChargingStationCommandService chargingStationCommandService;

    /**
     * Creates the handler.
     *
     * @param chargingStationCommandService the station command service
     */
    public ApplicationReadyEventHandler(ChargingStationCommandService chargingStationCommandService) {
        this.chargingStationCommandService = chargingStationCommandService;
    }

    /**
     * Triggers the seeding of the stations.
     *
     * @param event the application ready event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        log.info("Verifying if charging stations seeding is needed");
        chargingStationCommandService.handle(new SeedChargingStationsCommand());
    }
}
