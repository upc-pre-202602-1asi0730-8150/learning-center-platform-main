package com.electromove.charging.platform.u202113310.charging.application.commands;

import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;

/**
 * Command to assign a created session to its station (deduct energy and set the active session).
 *
 * @param stationId       the station id
 * @param sessionId       the session id
 * @param requestedEnergy the energy to deduct
 * @author Tello Palacios, Fabrizio Rafael
 */
public record AssignSessionToStationCommand(Long stationId, Long sessionId, Energy requestedEnergy) {
}
