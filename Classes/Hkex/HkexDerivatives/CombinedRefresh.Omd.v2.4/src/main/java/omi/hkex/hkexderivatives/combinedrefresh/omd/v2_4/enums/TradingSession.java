package omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.enums;

import java.util.Optional;

/**
 * Business Trading State
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSession {

    /**
     * Morning
     */
    MORNING((short) 1, "Morning"),

    /**
     * Afternoon
     */
    AFTERNOON((short) 2, "Afternoon"),

    /**
     * Day
     */
    DAY((short) 3, "Day"),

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
            case 1 -> Optional.of(MORNING);
            case 2 -> Optional.of(AFTERNOON);
            case 3 -> Optional.of(DAY);
            case 4 -> Optional.of(AFTER_HOURS);
            default -> Optional.empty();
        };
    }
}
