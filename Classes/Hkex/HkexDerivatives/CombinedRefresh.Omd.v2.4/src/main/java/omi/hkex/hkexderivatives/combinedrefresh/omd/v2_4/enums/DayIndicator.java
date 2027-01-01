package omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.enums;

import java.util.Optional;

/**
 * Session indicator used to distinguish between the previous and current business days for Settlement, GrossOI and NetOI
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum DayIndicator {

    /**
     * Current Business Day
     */
    CURRENT_BUSINESS_DAY(0, "Current Business Day"),

    /**
     * Previous Business Day
     */
    PREVIOUS_BUSINESS_DAY(1, "Previous Business Day");

    private final int wire;

    private final String description;

    DayIndicator(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<DayIndicator> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(CURRENT_BUSINESS_DAY);
            case 1 -> Optional.of(PREVIOUS_BUSINESS_DAY);
            default -> Optional.empty();
        };
    }
}
