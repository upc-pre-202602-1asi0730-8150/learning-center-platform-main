package com.electromove.charging.platform.u202113310.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources.ChargingSessionResource;

/**
 * Converts a {@link ChargingSession} into a {@link ChargingSessionResource}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public final class ChargingSessionResourceFromEntityAssembler {

    private ChargingSessionResourceFromEntityAssembler() {
    }

    /**
     * Converts the aggregate.
     *
     * @param session the session
     * @return the resource
     */
    public static ChargingSessionResource toResourceFromEntity(ChargingSession session) {
        return new ChargingSessionResource(
                session.getId(),
                session.getStationId(),
                session.getVehiclePlate(),
                EnergyResourceAssembler.toResourceFromEntity(session.getRequestedEnergy()),
                session.getRequestedAt(),
                session.getSessionStatus().name());
    }
}
