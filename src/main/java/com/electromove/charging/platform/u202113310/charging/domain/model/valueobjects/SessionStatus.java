package com.electromove.charging.platform.u202113310.charging.domain.model.valueobjects;

/**
 * Lifecycle status of a charging session.
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
public enum SessionStatus {
    /** Initial status of every persisted session. */
    PENDING,
    /** The session finished. */
    COMPLETED,
    /** The session was cancelled. */
    CANCELLED,
    /** The request was rejected (rejected requests are never persisted). */
    REJECTED
}
