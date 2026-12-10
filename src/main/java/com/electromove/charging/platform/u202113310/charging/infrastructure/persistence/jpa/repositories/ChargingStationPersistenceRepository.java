package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data repository of charging station persistence entities.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Repository
public interface ChargingStationPersistenceRepository extends JpaRepository<ChargingStationPersistenceEntity, Long> {

    /**
     * Lists all the stations ordered by id.
     *
     * @return the entities
     */
    List<ChargingStationPersistenceEntity> findAllByOrderByIdAsc();
}
