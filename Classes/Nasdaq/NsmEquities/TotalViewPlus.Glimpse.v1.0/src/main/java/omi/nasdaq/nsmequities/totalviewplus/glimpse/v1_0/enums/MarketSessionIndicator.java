package omi.nasdaq.nsmequities.totalviewplus.glimpse.v1_0.enums;

import java.util.Optional;

/**
 * Indicates the session/market the data originates from
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketSessionIndicator {

    /**
     * Value of the End of Snapshot message, which covers every market center and session
     */
    SNAPSHOT((short) 0, "Value of the End of Snapshot message, which covers every market center and session"),

    /**
     * Nasdaq 9PM-4AM Session
     */
    NASDAQ_9_PM_4AM_SESSION((short) 1, "Nasdaq 9PM-4AM Session"),

    /**
     * Nasdaq 4AM-9PM Session
     */
    NASDAQ_4_AM_9PM_SESSION((short) 2, "Nasdaq 4AM-9PM Session"),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS((short) 3, "Nasdaq Texas"),

    /**
     * PSX
     */
    PSX((short) 4, "PSX"),

    /**
     * Reserved for future use
     */
    RESERVED((short) 5, "Reserved for future use");

    private final short wire;

    private final String description;

    MarketSessionIndicator(short wire, String description) {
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
    public static Optional<MarketSessionIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SNAPSHOT);
            case 1 -> Optional.of(NASDAQ_9_PM_4AM_SESSION);
            case 2 -> Optional.of(NASDAQ_4_AM_9PM_SESSION);
            case 3 -> Optional.of(NASDAQ_TEXAS);
            case 4 -> Optional.of(PSX);
            case 5 -> Optional.of(RESERVED);
            default -> Optional.empty();
        };
    }
}
