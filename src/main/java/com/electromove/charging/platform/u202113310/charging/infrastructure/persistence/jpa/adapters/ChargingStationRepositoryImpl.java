package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202113310.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.assemblers.ChargingStationPersistenceAssembler;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.repositories.ChargingStationPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that bridges the domain station repository with Spring Data JPA.
 *
 * <p>Updates are applied to the managed entity that was read earlier in the same transaction, so the
 * optimistic locking {@code version} obtained at the original read is the one checked on flush. A new
 * entity is never built from the aggregate for an existing station, because that would replace the
 * version and hide concurrent modifications.</p>
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Repository
public class ChargingStationRepositoryImpl implements ChargingStationRepository {

    private final ChargingStationPersistenceRepository persistenceRepository;

    /**
     * Creates the adapter.
     *
     * @param persistenceRepository the Spring Data repository
     */
    public ChargingStationRepositoryImpl(ChargingStationPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public Optional<ChargingStation> findById(Long id) {
        return persistenceRepository.findById(id).map(ChargingStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ChargingStation> findAll() {
        return persistenceRepository.findAllByOrderByIdAsc().stream()
                .map(ChargingStationPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public long count() {
        return persistenceRepository.count();
    }

    @Override
    public ChargingStation save(ChargingStation station) {
        var entity = station.getId() == null
                ? new ChargingStationPersistenceEntity()
                : persistenceRepository.findById(station.getId()).orElseThrow();
        ChargingStationPersistenceAssembler.copyToPersistence(station, entity);
        // flush now so an optimistic locking failure surfaces inside the business transaction
        var saved = persistenceRepository.saveAndFlush(entity);
        return ChargingStationPersistenceAssembler.toDomainFromPersistence(saved);
    }
}
