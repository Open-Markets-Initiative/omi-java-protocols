package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Indicates the effect the Quote has on the Limit Up-Limit Down Price Band range
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitUpLimitDownLuldIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * Bid is Non-Executable
     */
    BID_PRICE_ABOVE_UPPER_LIMIT_PRICE_BAND('A'),

    /**
     * Offer is Non-Executable
     */
    OFFER_PRICE_BELOW_LOWER_LIMIT_PRICE_BAND('B');

    private static final LimitUpLimitDownLuldIndicator[] BY_WIRE = new LimitUpLimitDownLuldIndicator[256];

    static {
        for (LimitUpLimitDownLuldIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LimitUpLimitDownLuldIndicator(char wire) {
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
    public static LimitUpLimitDownLuldIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
