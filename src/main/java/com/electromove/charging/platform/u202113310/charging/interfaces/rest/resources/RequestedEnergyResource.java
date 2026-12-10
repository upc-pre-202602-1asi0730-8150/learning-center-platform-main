package com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.EnergyUnit;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/**
 * Energy as received in a charging session request.
 *
 * @param amount the amount, greater than zero, at most two decimals
 * @param unit   the unit ({@code KWH} or {@code WH})
 * @author Tello Palacios, Fabrizio Rafael
 */
@Schema(description = "Requested amount of energy")
public record RequestedEnergyResource(
        @Schema(example = "20.5")
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        BigDecimal amount,
        @Schema(example = "KWH")
        @NotNull(message = "{validation.not-null}")
        EnergyUnit unit) {
}
