package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202113310.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;

/**
 * Converts between {@link ChargingStation} and {@link ChargingStationPersistenceEntity}.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public final class ChargingStationPersistenceAssembler {

    private ChargingStationPersistenceAssembler() {
    }

    /**
     * Converts a persistence entity to the domain aggregate.
     *
     * @param entity the entity
     * @return the aggregate
     */
    public static ChargingStation toDomainFromPersistence(ChargingStationPersistenceEntity entity) {
        return ChargingStation.restore(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new Energy(entity.getAvailableEnergy().getAmount(), entity.getAvailableEnergy().getUnit()),
                entity.getActiveSessionId());
    }

    /**
     * Copies the state of the aggregate into an entity. The id and version of the entity are never touched,
     * so a managed entity keeps the version obtained when it was read.
     *
     * @param station the aggregate
     * @param entity  the entity to fill (new or managed)
     */
    public static void copyToPersistence(ChargingStation station, ChargingStationPersistenceEntity entity) {
        entity.setStationCode(station.getStationCode());
        entity.setLocationCode(station.getLocationCode());
        entity.setAvailableEnergy(new EnergyEmbeddable(
                station.getAvailableEnergy().amount(), station.getAvailableEnergy().unit()));
        entity.setActiveSessionId(station.getActiveSessionId());
    }
}
