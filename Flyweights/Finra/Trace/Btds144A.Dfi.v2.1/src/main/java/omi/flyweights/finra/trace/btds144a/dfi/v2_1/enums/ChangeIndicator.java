package omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums;

/**
 * Describes the price change(s) that the transaction caused for the issue traded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ChangeIndicator {

    /**
     * No Price Yield Changed
     */
    NO_PRICE_YIELD_CHANGED('0'),

    /**
     * Last Price Yield Changed
     */
    LAST_PRICE_YIELD_CHANGED('1'),

    /**
     * Low Price Yield Changed
     */
    LOW_PRICE_YIELD_CHANGED('2'),

    /**
     * Last Price Yield And Low Price Yield Changed
     */
    LAST_PRICE_YIELD_AND_LOW_PRICE_YIELD_CHANGED('3'),

    /**
     * High Price Yield Changed
     */
    HIGH_PRICE_YIELD_CHANGED('4'),

    /**
     * Last Price Yield And High Price Yield Changed
     */
    LAST_PRICE_YIELD_AND_HIGH_PRICE_YIELD_CHANGED('5'),

    /**
     * High Price Yield And Low Price Yield Changed
     */
    HIGH_PRICE_YIELD_AND_LOW_PRICE_YIELD_CHANGED('6'),

    /**
     * All Prices Yields Changed
     */
    ALL_PRICES_YIELDS_CHANGED('7');

    private static final ChangeIndicator[] BY_WIRE = new ChangeIndicator[256];

    static {
        for (ChangeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ChangeIndicator(char wire) {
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
    public static ChangeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
