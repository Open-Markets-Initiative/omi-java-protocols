package omi.flyweights.finra.finraorf.tdds.dfi.v2_1.enums;

/**
 * The Price Change Indicator field indicates if the high, low, and/or last sale prices were impacted by the current trade transaction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceChangeIndicator {

    /**
     * No price change
     */
    NO_PRICE_CHANGE('0'),

    /**
     * Last price changed
     */
    LAST_PRICE_CHANGED('1'),

    /**
     * Low price changed
     */
    LOW_PRICE_CHANGED('2'),

    /**
     * Last and low prices changed
     */
    LAST_AND_LOW_PRICES_CHANGED('3'),

    /**
     * High price changed
     */
    HIGH_PRICE_CHANGED('4'),

    /**
     * Last and High prices changed
     */
    LAST_AND_HIGH_PRICES_CHANGED('5'),

    /**
     * High and Low prices changed
     */
    HIGH_AND_LOW_PRICES_CHANGED('6'),

    /**
     * All prices changed
     */
    ALL_PRICES_CHANGED('7');

    private static final PriceChangeIndicator[] BY_WIRE = new PriceChangeIndicator[256];

    static {
        for (PriceChangeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceChangeIndicator(char wire) {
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
    public static PriceChangeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
