package com.electromove.charging.platform.u202113310.charging.infrastructure.persistence.jpa.embeddables;

import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Embeddable persistence representation of the {@code Energy} value object.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnergyEmbeddable {

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit", nullable = false, length = 10)
    private EnergyUnit unit;
}
