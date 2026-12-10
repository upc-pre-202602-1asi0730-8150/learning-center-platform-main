package com.electromove.charging.platform.u202113310.charging.application.internal.queryservices;

import com.electromove.charging.platform.u202113310.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202113310.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202113310.charging.domain.repositories.ChargingStationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of {@link ChargingStationQueryService}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Service
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {

    private final ChargingStationRepository chargingStationRepository;

    /**
     * Creates the service.
     *
     * @param chargingStationRepository the station repository
     */
    public ChargingStationQueryServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return chargingStationRepository.findAll();
    }
}
