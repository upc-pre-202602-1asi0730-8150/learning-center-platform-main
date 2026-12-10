package com.electromove.charging.platform.u202113310.charging.interfaces.rest.controllers;

import com.electromove.charging.platform.u202113310.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources.RegisterChargingSessionResource;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.transform.ChargingSessionResourceFromEntityAssembler;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.transform.RegisterChargingSessionCommandFromResourceAssembler;
import com.electromove.charging.platform.u202113310.shared.interfaces.rest.resources.ErrorResource;
import com.electromove.charging.platform.u202113310.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller that registers charging sessions.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@RestController
@RequestMapping(value = "/api/v1/charging-sessions", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Sessions", description = "Registration of charging sessions")
public class ChargingSessionsController {

    private final ChargingSessionCommandService chargingSessionCommandService;
    private final ResponseEntityAssembler responseEntityAssembler;

    /**
     * Creates the controller.
     *
     * @param chargingSessionCommandService the session command service
     * @param responseEntityAssembler       the assembler of HTTP responses from results
     */
    public ChargingSessionsController(ChargingSessionCommandService chargingSessionCommandService,
                                      ResponseEntityAssembler responseEntityAssembler) {
        this.chargingSessionCommandService = chargingSessionCommandService;
        this.responseEntityAssembler = responseEntityAssembler;
    }

    /**
     * Registers a charging session.
     *
     * @param resource the request body
     * @return HTTP 201 with the created session, or the corresponding error
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Register a charging session",
            description = "Registers a PENDING session and deducts the requested energy from the station.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Session registered",
                    content = @Content(schema = @Schema(implementation = ChargingSessionResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid data",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "404", description = "Charging station not found",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "409", description = "Charging station unavailable or concurrent conflict",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "422", description = "Different unit or insufficient energy",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class)))
    })
    public ResponseEntity<?> registerChargingSession(@Valid @RequestBody RegisterChargingSessionResource resource) {
        var command = RegisterChargingSessionCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = chargingSessionCommandService.handle(command);
        return responseEntityAssembler.toResponseEntityFromResult(
                result, ChargingSessionResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }
}
