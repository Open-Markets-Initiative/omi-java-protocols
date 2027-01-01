package omi.flyweights.siac.cts.output.cta.v1_91.enums;

/**
 * Identifies the Limit Up-Limit Down action related to a security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitUpLimitDownIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * Limit Up-Limit Down Price Band
     */
    LIMIT_UP_LIMIT_DOWN_PRICE_BAND('A'),

    /**
     * Republished Limit Up-Limit Down Price Band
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
     * National Best Bid and National Best Offer Limit State Entered
     */
    NATIONAL_BEST_BID_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_ENTERED('G'),

    /**
     * National Best Bid and National Best Offer Limit State Exited
     */
    NATIONAL_BEST_BID_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_EXITED('H'),

    /**
     * National Best Bid Limit State Entered and National Best Offer Limit State Exited
     */
    NATIONAL_BEST_BID_LIMIT_STATE_ENTERED_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_EXITED('I'),

    /**
     * National Best Bid Limit State Exited and National Best Offer Limit State Entered
     */
    NATIONAL_BEST_BID_LIMIT_STATE_EXITED_AND_NATIONAL_BEST_OFFER_LIMIT_STATE_ENTERED('J');

    private static final LimitUpLimitDownIndicator[] BY_WIRE = new LimitUpLimitDownIndicator[256];

    static {
        for (LimitUpLimitDownIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LimitUpLimitDownIndicator(char wire) {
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
    public static LimitUpLimitDownIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
