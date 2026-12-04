package omi.finra.trace.btds144a.dfi.v2_1.enums;

import java.util.Optional;

/**
 * Describes the price change(s) that the transaction caused for the issue traded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ChangeIndicator {

    /**
     * No Price Yield Changed
     */
    NO_PRICE_YIELD_CHANGED('0', "No Price Yield Changed"),

    /**
     * Last Price Yield Changed
     */
    LAST_PRICE_YIELD_CHANGED('1', "Last Price Yield Changed"),

    /**
     * Low Price Yield Changed
     */
    LOW_PRICE_YIELD_CHANGED('2', "Low Price Yield Changed"),

    /**
     * Last Price Yield And Low Price Yield Changed
     */
    LAST_PRICE_YIELD_AND_LOW_PRICE_YIELD_CHANGED('3', "Last Price Yield And Low Price Yield Changed"),

    /**
     * High Price Yield Changed
     */
    HIGH_PRICE_YIELD_CHANGED('4', "High Price Yield Changed"),

    /**
     * Last Price Yield And High Price Yield Changed
     */
    LAST_PRICE_YIELD_AND_HIGH_PRICE_YIELD_CHANGED('5', "Last Price Yield And High Price Yield Changed"),

    /**
     * High Price Yield And Low Price Yield Changed
     */
    HIGH_PRICE_YIELD_AND_LOW_PRICE_YIELD_CHANGED('6', "High Price Yield And Low Price Yield Changed"),

    /**
     * All Prices Yields Changed
     */
    ALL_PRICES_YIELDS_CHANGED('7', "All Prices Yields Changed");

    private final char wire;

    private final String description;

    ChangeIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<ChangeIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NO_PRICE_YIELD_CHANGED);
            case '1' -> Optional.of(LAST_PRICE_YIELD_CHANGED);
            case '2' -> Optional.of(LOW_PRICE_YIELD_CHANGED);
            case '3' -> Optional.of(LAST_PRICE_YIELD_AND_LOW_PRICE_YIELD_CHANGED);
            case '4' -> Optional.of(HIGH_PRICE_YIELD_CHANGED);
            case '5' -> Optional.of(LAST_PRICE_YIELD_AND_HIGH_PRICE_YIELD_CHANGED);
            case '6' -> Optional.of(HIGH_PRICE_YIELD_AND_LOW_PRICE_YIELD_CHANGED);
            case '7' -> Optional.of(ALL_PRICES_YIELDS_CHANGED);
            default -> Optional.empty();
        };
    }
}
