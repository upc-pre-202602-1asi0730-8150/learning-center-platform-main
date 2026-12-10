package com.electromove.charging.platform.u202113310.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources.ChargingStationResource;

/**
 * Converts a {@link ChargingStation} into a {@link ChargingStationResource}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public final class ChargingStationResourceFromEntityAssembler {

    private ChargingStationResourceFromEntityAssembler() {
    }

    /**
     * Converts the aggregate.
     *
     * @param station the station
     * @return the resource
     */
    public static ChargingStationResource toResourceFromEntity(ChargingStation station) {
        return new ChargingStationResource(
                station.getId(),
                station.getStationCode(),
                station.getLocationCode(),
                EnergyResourceAssembler.toResourceFromEntity(station.getAvailableEnergy()),
                station.getActiveSessionId(),
                station.getStationStatus().name());
    }
}
