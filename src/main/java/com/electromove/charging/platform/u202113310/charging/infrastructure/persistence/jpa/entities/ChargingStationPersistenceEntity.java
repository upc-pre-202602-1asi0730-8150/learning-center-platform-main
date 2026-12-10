package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.electromove.charging.platform.u202113310.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA entity of the charging station. The station status is not stored because it is computed.
 * The {@code version} column enables optimistic locking.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Entity
@Table(name = "charging_stations")
@Getter
@Setter
@NoArgsConstructor
public class ChargingStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "station_code", nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(name = "location_code", nullable = false, length = 50)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_energy_unit", nullable = false, length = 10))
    })
    private EnergyEmbeddable availableEnergy;

    @Column(name = "active_session_id")
    private Long activeSessionId;

    @Version
    @Column(name = "version", nullable = false)
    private Long version;
}
