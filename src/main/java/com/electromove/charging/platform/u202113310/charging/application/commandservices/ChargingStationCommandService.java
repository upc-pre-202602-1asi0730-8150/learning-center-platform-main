package com.electromove.charging.platform.u202113310.charging.application.commandservices;

import com.electromove.charging.platform.u202113310.charging.application.commands.AssignSessionToStationCommand;
import com.electromove.charging.platform.u202113310.charging.application.commands.SeedChargingStationsCommand;

/**
 * Command service of the charging station aggregate.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public interface ChargingStationCommandService {

    /**
     * Seeds the initial stations when none exists.
     *
     * @param command the command
     */
    void handle(SeedChargingStationsCommand command);

    /**
     * Assigns a session to its station. Business rule violations are thrown as domain exceptions
     * so the enclosing transaction is rolled back.
     *
     * @param command the command
     */
    void handle(AssignSessionToStationCommand command);
}
