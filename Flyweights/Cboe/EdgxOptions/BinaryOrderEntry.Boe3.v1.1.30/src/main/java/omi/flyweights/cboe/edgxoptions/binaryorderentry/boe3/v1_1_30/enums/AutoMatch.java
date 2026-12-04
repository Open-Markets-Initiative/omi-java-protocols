package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Better-priced responses will be matched by the Contra side
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AutoMatch {

    /**
     * Disabled Default
     */
    DISABLED_DEFAULT('0'),

    /**
     * Market
     */
    MARKET('1'),

    /**
     * Limit
     */
    LIMIT('2'),

    /**
     * Market No Starting Price Adjustments
     */
    MARKET_NO_STARTING_PRICE_ADJUSTMENTS('3'),

    /**
     * Limit No Starting Price Adjustments
     */
    LIMIT_NO_STARTING_PRICE_ADJUSTMENTS('4');

    private static final AutoMatch[] BY_WIRE = new AutoMatch[256];

    static {
        for (AutoMatch value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AutoMatch(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AutoMatch get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
