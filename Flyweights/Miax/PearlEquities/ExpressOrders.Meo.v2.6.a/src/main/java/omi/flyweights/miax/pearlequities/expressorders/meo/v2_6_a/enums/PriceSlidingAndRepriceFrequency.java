package omi.flyweights.miax.pearlequities.expressorders.meo.v2_6_a.enums;

/**
 * Price Sliding and Reprice Frequency
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceSlidingAndRepriceFrequency {

    /**
     * Reprice Once
     */
    REPRICE_ONCE('D'),

    /**
     * Reprice Once But Cancel If Crossed At Entry
     */
    REPRICE_ONCE_BUT_CANCEL_IF_CROSSED_AT_ENTRY('C'),

    /**
     * Reprice Multiple Times
     */
    REPRICE_MULTIPLE_TIMES('M'),

    /**
     * No Price Sliding
     */
    NO_PRICE_SLIDING('N'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('Q');

    private static final PriceSlidingAndRepriceFrequency[] BY_WIRE = new PriceSlidingAndRepriceFrequency[256];

    static {
        for (PriceSlidingAndRepriceFrequency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceSlidingAndRepriceFrequency(char wire) {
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
    public static PriceSlidingAndRepriceFrequency get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
