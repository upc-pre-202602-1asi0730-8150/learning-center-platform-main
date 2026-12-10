package com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Charging session as returned by the API.
 *
 * @param id              the session id
 * @param stationId       the station id
 * @param vehiclePlate    the vehicle plate
 * @param requestedEnergy the requested energy
 * @param requestedAt     the request timestamp ({@code yyyy-MM-dd HH:mm:ss})
 * @param sessionStatus   the session status
 * @author Tello Palacios, Fabrizio Rafael
 */
@Schema(description = "Charging session")
public record ChargingSessionResource(
        Long id,
        Long stationId,
        String vehiclePlate,
        EnergyResource requestedEnergy,
        @Schema(example = "2026-12-10 09:30:00", type = "string")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt,
        String sessionStatus) {
}
