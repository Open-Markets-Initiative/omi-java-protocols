package omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums;

/**
 * Describes the price change(s) that the transaction caused for the issue traded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ChangeIndicator {

    /**
     * No Changed
     */
    NO_CHANGED('0'),

    /**
     * Last Price Changed
     */
    LAST_PRICE_CHANGED('1'),

    /**
     * Low Price Changed
     */
    LOW_PRICE_CHANGED('2'),

    /**
     * Last Price And Low Price Changed
     */
    LAST_PRICE_AND_LOW_PRICE_CHANGED('3'),

    /**
     * High Price Changed
     */
    HIGH_PRICE_CHANGED('4'),

    /**
     * Last Price And High Price Changed
     */
    LAST_PRICE_AND_HIGH_PRICE_CHANGED('5'),

    /**
     * High Price And Low Price Changed
     */
    HIGH_PRICE_AND_LOW_PRICE_CHANGED('6'),

    /**
     * All Prices Changed
     */
    ALL_PRICES_CHANGED('7');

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
