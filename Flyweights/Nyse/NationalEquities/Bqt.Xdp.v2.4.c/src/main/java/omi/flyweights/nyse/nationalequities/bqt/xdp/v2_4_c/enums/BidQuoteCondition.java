package omi.flyweights.nyse.nationalequities.bqt.xdp.v2_4_c.enums;

/**
 * Bid Quote Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BidQuoteCondition {

    /**
     * Closing
     */
    CLOSING('C'),

    /**
     * Opening Quote
     */
    OPENING_QUOTE('O'),

    /**
     * Regular Quote
     */
    REGULAR_QUOTE('R'),

    /**
     * Slow On The Bid And Ask Due To Set Slow List
     */
    SLOW_ON_THE_BID_AND_ASK_DUE_TO_SET_SLOW_LIST('W');

    private static final BidQuoteCondition[] BY_WIRE = new BidQuoteCondition[256];

    static {
        for (BidQuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BidQuoteCondition(char wire) {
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
    public static BidQuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
