package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository of charging session persistence entities.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Repository
public interface ChargingSessionPersistenceRepository extends JpaRepository<ChargingSessionPersistenceEntity, Long> {
}
