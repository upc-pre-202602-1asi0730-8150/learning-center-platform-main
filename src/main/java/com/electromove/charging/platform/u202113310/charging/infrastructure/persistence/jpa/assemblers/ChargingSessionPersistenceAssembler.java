package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;

/**
 * Converts between {@link ChargingSession} and {@link ChargingSessionPersistenceEntity}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public final class ChargingSessionPersistenceAssembler {

    private ChargingSessionPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to the domain aggregate.
     *
     * @param entity the entity
     * @return the aggregate
     */
    public static ChargingSession toDomainFromPersistence(ChargingSessionPersistenceEntity entity) {
        return ChargingSession.restore(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                new Energy(entity.getRequestedEnergy().getAmount(), entity.getRequestedEnergy().getUnit()),
                entity.getSessionStatus(),
                entity.getRequestedAt());
    }

    /**
     * Converts a domain aggregate to a new persistence entity.
     *
     * @param session the aggregate
     * @return the entity
     */
    public static ChargingSessionPersistenceEntity toPersistenceFromDomain(ChargingSession session) {
        var entity = new ChargingSessionPersistenceEntity();
        entity.setStationId(session.getStationId());
        entity.setVehiclePlate(session.getVehiclePlate());
        entity.setRequestedEnergy(new EnergyEmbeddable(
                session.getRequestedEnergy().amount(), session.getRequestedEnergy().unit()));
        entity.setSessionStatus(session.getSessionStatus());
        entity.setRequestedAt(session.getRequestedAt());
        return entity;
    }
}
