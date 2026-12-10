package com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * Energy as returned by the API.
 *
 * @param amount the amount
 * @param unit   the unit ({@code KWH} or {@code WH})
 * @author Tello Palacios, Fabrizio Rafael
 */
@Schema(description = "Amount of energy")
public record EnergyResource(
        @Schema(example = "80.00") BigDecimal amount,
        @Schema(example = "KWH") String unit) {
}
