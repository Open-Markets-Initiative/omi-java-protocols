package omi.hkex.hkexderivatives.combinedrefresh.omd.v2_3.enums;

import java.util.Optional;

/**
 * Business Trading State
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSession {

    /**
     * Day
     */
    DAY((short) 1, "Day"),

    /**
     * Morning
     */
    MORNING((short) 2, "Morning"),

    /**
     * Afternoon
     */
    AFTERNOON((short) 3, "Afternoon"),

    /**
     * After Hours
     */
    AFTER_HOURS((short) 4, "After Hours");

    private final short wire;

    private final String description;

    TradingSession(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<TradingSession> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DAY);
            case 2 -> Optional.of(MORNING);
            case 3 -> Optional.of(AFTERNOON);
            case 4 -> Optional.of(AFTER_HOURS);
            default -> Optional.empty();
        };
    }
}
