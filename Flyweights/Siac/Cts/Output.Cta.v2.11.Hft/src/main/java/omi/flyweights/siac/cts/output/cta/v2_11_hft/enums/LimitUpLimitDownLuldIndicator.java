package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Identifies the Limit Up-Limit Down action related to a security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitUpLimitDownLuldIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * Limit Up Limit Down Price Band
     */
    LIMIT_UP_LIMIT_DOWN_PRICE_BAND('A'),

    /**
     * Republished Limit Up Limit Down Price Band
     */
    REPUBLISHED_LIMIT_UP_LIMIT_DOWN_PRICE_BAND('B'),

    /**
     * National Best Bid Limit State Entered
     */
    NATIONAL_BEST_BID_LIMIT_STATE_ENTERED('C'),

    /**
     * National Best Bid Limit State Exited
     */
    NATIONAL_BEST_BID_LIMIT_STATE_EXITED('D'),

    /**
     * National Best Offer Limit State Entered
     */
    NATIONAL_BEST_OFFER_LIMIT_STATE_ENTERED('E'),

    /**
     * National Best Offer Limit State Exited
     */
    NATIONAL_BEST_OFFER_LIMIT_STATE_EXITED('F'),

    /**
     * National Best Bid And National Best Offer Limit State Entered
     */
    NATIONAL_BEST_BID_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_ENTERED('G'),

    /**
     * National Best Bid And National Best Offer Limit State Exited
     */
    NATIONAL_BEST_BID_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_EXITED('H'),

    /**
     * National Best Bid Limit State Entered And National Best Offer Limit State Exited
     */
    NATIONAL_BEST_BID_LIMIT_STATE_ENTERED_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_EXITED('I'),

    /**
     * National Best Bid Limit State Exited And National Best Offer Limit State Entered
     */
    NATIONAL_BEST_BID_LIMIT_STATE_EXITED_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_ENTERED('J');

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
