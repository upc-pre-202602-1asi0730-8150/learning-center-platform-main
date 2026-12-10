package com.electromove.charging.platform.u202113310.charging.domain.repositories;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

/**
 * Domain port for charging station persistence.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public interface ChargingStationRepository {

    /**
     * Finds a station by id.
     *
     * @param id the station id
     * @return the station, if it exists
     */
    Optional<ChargingStation> findById(Long id);

    /**
     * Lists all the stations ordered by id.
     *
     * @return the stations
     */
    List<ChargingStation> findAll();

    /**
     * Counts the stored stations.
     *
     * @return the number of stations
     */
    long count();

    /**
     * Saves a station. Updates keep the optimistic locking version obtained when the station was read.
     *
     * @param station the station
     * @return the saved station
     */
    ChargingStation save(ChargingStation station);
}
