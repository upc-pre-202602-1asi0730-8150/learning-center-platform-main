package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202113310.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.assemblers.ChargingSessionPersistenceAssembler;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.repositories.ChargingSessionPersistenceRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository adapter that bridges the domain session repository with Spring Data JPA.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Repository
public class ChargingSessionRepositoryImpl implements ChargingSessionRepository {

    private final ChargingSessionPersistenceRepository persistenceRepository;

    /**
     * Creates the adapter.
     *
     * @param persistenceRepository the Spring Data repository
     */
    public ChargingSessionRepositoryImpl(ChargingSessionPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public ChargingSession save(ChargingSession session) {
        var saved = persistenceRepository.saveAndFlush(
                ChargingSessionPersistenceAssembler.toPersistenceFromDomain(session));
        return ChargingSessionPersistenceAssembler.toDomainFromPersistence(saved);
    }
}
