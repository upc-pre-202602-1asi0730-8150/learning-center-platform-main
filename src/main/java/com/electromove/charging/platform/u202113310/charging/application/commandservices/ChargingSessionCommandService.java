package com.electromove.charging.platform.u202113310.charging.application.commandservices;

import com.electromove.charging.platform.u202113310.charging.application.commands.RegisterChargingSessionCommand;
import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202113310.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202113310.shared.application.result.Result;

/**
 * Command service of the charging session aggregate.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public interface ChargingSessionCommandService {

    /**
     * Registers a charging session.
     *
     * @param command the command
     * @return the created session, or the application error that rejected the request
     */
    Result<ChargingSession, ApplicationError> handle(RegisterChargingSessionCommand command);
}
