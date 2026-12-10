package com.electromove.charging.platform.u202113310.charging.interfaces.rest.controllers;

import com.electromove.charging.platform.u202113310.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202113310.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202113310.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller that exposes the charging stations.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@RestController
@RequestMapping(value = "/api/v1/charging-stations", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Stations", description = "Available charging stations")
public class ChargingStationsController {

    private final ChargingStationQueryService chargingStationQueryService;

    /**
     * Creates the controller.
     *
     * @param chargingStationQueryService the station query service
     */
    public ChargingStationsController(ChargingStationQueryService chargingStationQueryService) {
        this.chargingStationQueryService = chargingStationQueryService;
    }

    /**
     * Lists all the charging stations.
     *
     * @return HTTP 200 with the stations
     */
    @GetMapping
    @Operation(summary = "List charging stations",
            description = "Returns every charging station with its computed status.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stations retrieved",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ChargingStationResource.class))))
    })
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var stations = chargingStationQueryService.handle(new GetAllChargingStationsQuery());
        var resources = stations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
