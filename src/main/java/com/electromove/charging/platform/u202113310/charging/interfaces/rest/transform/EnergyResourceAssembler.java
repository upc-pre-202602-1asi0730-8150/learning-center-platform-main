package com.electromove.charging.platform.u202113310.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources.EnergyResource;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;

/**
 * Converts an {@link Energy} into an {@link EnergyResource}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public final class EnergyResourceAssembler {

    private EnergyResourceAssembler() {
    }

    /**
     * Converts the value object.
     *
     * @param energy the energy
     * @return the resource
     */
    public static EnergyResource toResourceFromEntity(Energy energy) {
        return new EnergyResource(energy.amount(), energy.unit().name());
    }
}
