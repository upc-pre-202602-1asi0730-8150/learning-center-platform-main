package com.electromove.charging.platform.u202113310.charging.domain.model.valueobjects;

/**
 * Computed status of a charging station. It is never persisted.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public enum StationStatus {
    /** Energy is available and no session is active. */
    AVAILABLE,
    /** There is no energy or a session is active. */
    UNAVAILABLE
}
