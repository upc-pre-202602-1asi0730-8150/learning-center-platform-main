package com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Charging station as returned by the API.
 *
 * @param id              the station id
 * @param stationCode     the station code
 * @param locationCode    the location code
 * @param availableEnergy the available energy
 * @param activeSessionId the active session id, {@code null} when there is none
 * @param stationStatus   the computed status ({@code AVAILABLE} or {@code UNAVAILABLE})
 * @author Tello Palacios, Fabrizio Rafael
 */
@Schema(description = "Charging station")
@JsonInclude(JsonInclude.Include.ALWAYS)
public record ChargingStationResource(
        Long id,
        String stationCode,
        String locationCode,
        EnergyResource availableEnergy,
        Long activeSessionId,
        String stationStatus) {
}
