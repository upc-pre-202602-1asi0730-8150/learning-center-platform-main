package com.electromove.charging.platform.u202113310.charging.application.queryservices;

import com.electromove.charging.platform.u202113310.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingStation;

import java.util.List;

/**
 * Query service of the charging station aggregate.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public interface ChargingStationQueryService {

    /**
     * Lists all the charging stations.
     *
     * @param query the query
     * @return the stations
     */
    List<ChargingStation> handle(GetAllChargingStationsQuery query);
}
