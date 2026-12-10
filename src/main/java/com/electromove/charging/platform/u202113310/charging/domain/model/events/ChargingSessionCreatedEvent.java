package com.electromove.charging.platform.u202113310.charging.domain.model.events;

import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Domain event published after a charging session is saved and before the transaction commits.
 *
 * @param stationId       the id of the requested station
 * @param sessionId       the generated id of the session
 * @param requestedEnergy the requested energy
 * @param requestedAt     the request timestamp
 * @author Tello Palacios, Fabrizio Rafael
 */
public record ChargingSessionCreatedEvent(
        Long stationId,
        Long sessionId,
        Energy requestedEnergy,
        LocalDateTime requestedAt) {
}
