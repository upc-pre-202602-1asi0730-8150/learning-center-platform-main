package com.electromove.charging.platform.u202113310.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202113310.charging.application.commands.RegisterChargingSessionCommand;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources.RegisterChargingSessionResource;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;

/**
 * Converts a {@link RegisterChargingSessionResource} into a {@link RegisterChargingSessionCommand}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public final class RegisterChargingSessionCommandFromResourceAssembler {

    private RegisterChargingSessionCommandFromResourceAssembler() {
    }

    /**
     * Converts the resource. An invalid energy amount raises a domain validation exception (HTTP 400).
     *
     * @param resource the validated resource
     * @return the command
     */
    public static RegisterChargingSessionCommand toCommandFromResource(RegisterChargingSessionResource resource) {
        var energy = new Energy(resource.requestedEnergy().amount(), resource.requestedEnergy().unit());
        return new RegisterChargingSessionCommand(
                resource.stationId(), resource.vehiclePlate(), energy, resource.requestedAt());
    }
}
