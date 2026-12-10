package com.electromove.charging.platform.u202113310.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Body of every error response.
 *
 * @param status  the HTTP status code
 * @param message the localized error message
 * @author Tello Palacios, Fabrizio Rafael
 */
@Schema(description = "Error response")
public record ErrorResource(
        @Schema(example = "409") int status,
        @Schema(example = "Charging station is unavailable.") String message) {
}
