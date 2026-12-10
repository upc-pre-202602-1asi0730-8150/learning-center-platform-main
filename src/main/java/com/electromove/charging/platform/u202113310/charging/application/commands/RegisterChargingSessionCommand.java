package com.electromove.charging.platform.u202113310.charging.application.commands;

import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Command to register a charging session.
 *
 * @param stationId       the id of the requested station
 * @param vehiclePlate    the vehicle plate
 * @param requestedEnergy the requested energy
 * @param requestedAt     the request timestamp
 * @author Tello Palacios, Fabrizio Rafael
 */
public record RegisterChargingSessionCommand(
        Long stationId,
        String vehiclePlate,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {
}
