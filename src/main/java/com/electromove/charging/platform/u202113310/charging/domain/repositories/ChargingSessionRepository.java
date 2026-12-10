package com.electromove.charging.platform.u202113310.charging.domain.repositories;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingSession;

/**
 * Domain port for charging session persistence.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public interface ChargingSessionRepository {

    /**
     * Saves a new session and returns it with its generated id.
     *
     * @param session the session
     * @return the saved session
     */
    ChargingSession save(ChargingSession session);
}
