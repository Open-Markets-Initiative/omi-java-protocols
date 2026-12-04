package omi.euronext.optiq.marketdatagateway.sbe.v5_23.enums;

import java.util.Optional;

/**
 * tradingPeriod
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingPeriodOptional {

    /**
     * Opening
     */
    OPENING((short) 1, "Opening"),

    /**
     * Standard
     */
    STANDARD((short) 2, "Standard"),

    /**
     * Closing
     */
    CLOSING((short) 3, "Closing"),

    /**
     * tradingPeriod
     */
    NO_VALUE((short) 255, "tradingPeriod");

    private final short wire;

    private final String description;

    TradingPeriodOptional(short wire, String description) {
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
    public static Optional<TradingPeriodOptional> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(OPENING);
            case 2 -> Optional.of(STANDARD);
            case 3 -> Optional.of(CLOSING);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
