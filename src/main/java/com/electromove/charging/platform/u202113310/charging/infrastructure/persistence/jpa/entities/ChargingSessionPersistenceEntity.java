package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202113310.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.electromove.charging.platform.u202113310.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA entity of the charging session.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Entity
@Table(name = "charging_sessions")
@Getter
@Setter
@NoArgsConstructor
public class ChargingSessionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "station_id", nullable = false)
    private Long stationId;

    @Column(name = "vehicle_plate", nullable = false, length = 6)
    private String vehiclePlate;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_energy_unit", nullable = false, length = 10))
    })
    private EnergyEmbeddable requestedEnergy;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_status", nullable = false, length = 20)
    private SessionStatus sessionStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
