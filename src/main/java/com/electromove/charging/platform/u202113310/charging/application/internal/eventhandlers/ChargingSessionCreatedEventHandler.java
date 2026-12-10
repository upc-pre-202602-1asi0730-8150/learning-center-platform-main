package com.electromove.charging.platform.u202113310.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202113310.charging.application.commandservices.ChargingStationCommandService;
import com.electromove.charging.platform.u202113310.charging.application.commands.AssignSessionToStationCommand;
import com.electromove.charging.platform.u202113310.charging.domain.model.events.ChargingSessionCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Synchronous handler of {@link ChargingSessionCreatedEvent}. It runs inside the transaction that
 * saved the session, so a failure rolls back both the session insert and the station update.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Service
public class ChargingSessionCreatedEventHandler {

    private final ChargingStationCommandService chargingStationCommandService;

    /**
     * Creates the handler.
     *
     * @param chargingStationCommandService the station command service
     */
    public ChargingSessionCreatedEventHandler(ChargingStationCommandService chargingStationCommandService) {
        this.chargingStationCommandService = chargingStationCommandService;
    }

    /**
     * Handles the event: the station service ignores the event when the session was already
     * processed, otherwise it revalidates and applies the energy deduction.
     *
     * @param event the event
     */
    @EventListener
    public void on(ChargingSessionCreatedEvent event) {
        chargingStationCommandService.handle(new AssignSessionToStationCommand(
                event.stationId(), event.sessionId(), event.requestedEnergy()));
    }
}
