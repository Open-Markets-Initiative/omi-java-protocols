package omi.nasdaq.nsmequities.totalviewplus.itch.v1_0.enums;

import java.util.Optional;

/**
 * Indicates the session/market the data originates from
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketSessionIndicator {

    /**
     * Nasdaq 9PM - 4AM ET Session
     */
    NASDAQ_9_PM_4_AM_ET_SESSION((short) 1, "Nasdaq 9PM - 4AM ET Session"),

    /**
     * Nasdaq 4AM - 8PM ET Session
     */
    NASDAQ_4_AM_8_PM_ET_SESSION((short) 2, "Nasdaq 4AM - 8PM ET Session"),

    /**
     * Nasdaq Texas (7:00 AM to 7:00 PM ET)
     */
    NASDAQ_TEXAS((short) 3, "Nasdaq Texas (7:00 AM to 7:00 PM ET)"),

    /**
     * Nasdaq PSX (8:00 AM to 5:00 PM ET)
     */
    PSX((short) 4, "Nasdaq PSX (8:00 AM to 5:00 PM ET)"),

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
            case 1 -> Optional.of(NASDAQ_9_PM_4_AM_ET_SESSION);
            case 2 -> Optional.of(NASDAQ_4_AM_8_PM_ET_SESSION);
            case 3 -> Optional.of(NASDAQ_TEXAS);
            case 4 -> Optional.of(PSX);
            case 5 -> Optional.of(RESERVED);
            default -> Optional.empty();
        };
    }
}
