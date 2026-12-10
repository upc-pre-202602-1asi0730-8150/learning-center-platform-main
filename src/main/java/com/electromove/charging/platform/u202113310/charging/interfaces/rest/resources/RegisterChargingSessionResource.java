package com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

/**
 * Request body to register a charging session.
 *
 * @param stationId       the id of the station
 * @param vehiclePlate    three uppercase letters followed by three digits, without spaces or hyphens
 * @param requestedEnergy the requested energy
 * @param requestedAt     the request timestamp, formatted as {@code yyyy-MM-dd HH:mm:ss} (America/Lima)
 * @author Tello Palacios, Fabrizio Rafael
 */
@Schema(description = "Request to register a charging session")
public record RegisterChargingSessionResource(
        @Schema(example = "1")
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        Long stationId,
        @Schema(example = "ABC123")
        @NotNull(message = "{validation.not-null}")
        @Pattern(regexp = "[A-Z]{3}[0-9]{3}", message = "{validation.plate}")
        String vehiclePlate,
        @NotNull(message = "{validation.not-null}")
        @Valid
        RequestedEnergyResource requestedEnergy,
        @Schema(example = "2026-12-10 09:30:00", type = "string")
        @NotNull(message = "{validation.not-null}")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt) {
}
