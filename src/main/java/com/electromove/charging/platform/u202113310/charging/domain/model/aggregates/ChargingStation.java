package com.electromove.charging.platform.u202113310.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202113310.charging.domain.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202113310.charging.domain.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202113310.charging.domain.exceptions.StationUnavailableException;
import com.electromove.charging.platform.u202113310.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202113310.shared.domain.exceptions.DomainValidationException;
import com.electromove.charging.platform.u202113310.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202113310.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.util.regex.Pattern;

/**
 * Aggregate root that represents a charging station.
 *
 * <p>The station status is not stored: it is computed from the available energy and the active session.</p>
 *
 * @author Tello Palacios, Fabrizio Rafael
 */
@Getter
public class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {

    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("EM-[0-9]{6}");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private Energy availableEnergy;
    private Long activeSessionId;

    private ChargingStation(Long id, String stationCode, String locationCode,
                            Energy availableEnergy, Long activeSessionId) {
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = activeSessionId;
    }

    /**
     * Creates a brand-new station without an active session.
     *
     * @param stationCode     the unique code, {@code EM-} followed by six digits
     * @param locationCode    the mandatory location code
     * @param availableEnergy the initial available energy
     * @return the new station
     */
    public static ChargingStation register(String stationCode, String locationCode, Energy availableEnergy) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new DomainValidationException("error.station.code.invalid");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new DomainValidationException("error.station.location.required");
        }
        if (availableEnergy == null) {
            throw new DomainValidationException("error.energy.required");
        }
        return new ChargingStation(null, stationCode, locationCode, availableEnergy, null);
    }

    /**
     * Rebuilds a station from persisted state.
     *
     * @param id              the identifier
     * @param stationCode     the station code
     * @param locationCode    the location code
     * @param availableEnergy the available energy
     * @param activeSessionId the active session id, or null
     * @return the station
     */
    public static ChargingStation restore(Long id, String stationCode, String locationCode,
                                          Energy availableEnergy, Long activeSessionId) {
        return new ChargingStation(id, stationCode, locationCode, availableEnergy, activeSessionId);
    }

    /**
     * Computes the current status of the station.
     *
     * @return {@link StationStatus#AVAILABLE} when there is energy and no active session
     */
    public StationStatus getStationStatus() {
        return availableEnergy.isPositive() && activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    /**
     * Tells whether the station can start a new charging session.
     *
     * @return true only when the status is {@link StationStatus#AVAILABLE}
     */
    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    /**
     * Tells whether the given session is the one already assigned to this station.
     *
     * @param sessionId the session id
     * @return true when it is the active session
     */
    public boolean hasAlreadyProcessed(Long sessionId) {
        return activeSessionId != null && activeSessionId.equals(sessionId);
    }

    /**
     * Verifies, in the order required by the business rules, that the station can serve the energy:
     * eligibility, then unit, then amount. Nothing is modified.
     *
     * @param requestedEnergy the requested energy
     * @throws StationUnavailableException  when the station is not eligible
     * @throws EnergyUnitMismatchException  when the unit differs from the station unit
     * @throws InsufficientEnergyException  when the amount exceeds the available energy
     */
    public void ensureCanServe(Energy requestedEnergy) {
        if (!isEligibleForCharging()) {
            throw new StationUnavailableException();
        }
        if (!availableEnergy.hasSameUnitAs(requestedEnergy)) {
            throw new EnergyUnitMismatchException();
        }
        if (requestedEnergy.isGreaterThan(availableEnergy)) {
            throw new InsufficientEnergyException();
        }
    }

    /**
     * Assigns a session to the station: revalidates the rules, deducts the energy and marks the
     * session as active.
     *
     * @param sessionId       the id of the session
     * @param requestedEnergy the energy to deduct
     */
    public void assignSession(Long sessionId, Energy requestedEnergy) {
        ensureCanServe(requestedEnergy);
        this.availableEnergy = this.availableEnergy.subtract(requestedEnergy);
        this.activeSessionId = sessionId;
    }
}
