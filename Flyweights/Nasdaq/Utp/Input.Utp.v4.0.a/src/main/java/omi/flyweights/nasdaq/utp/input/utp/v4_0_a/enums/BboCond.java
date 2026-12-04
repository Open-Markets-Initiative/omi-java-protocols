package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums;

/**
 * BBO Quote Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboCond {

    /**
     * Manual Ask Automated Bid
     */
    MANUAL_ASK_AUTOMATED_BID('A'),

    /**
     * Manual Bid Automated Ask
     */
    MANUAL_BID_AUTOMATED_ASK('B'),

    /**
     * Fast Trading
     */
    FAST_TRADING('F'),

    /**
     * Manual Bid And Ask
     */
    MANUAL_BID_AND_ASK('H'),

    /**
     * Order Imbalance
     */
    ORDER_IMBALANCE('I'),

    /**
     * Closed Quote
     */
    CLOSED_QUOTE('L'),

    /**
     * Non Firm Quote
     */
    NON_FIRM_QUOTE('N'),

    /**
     * Opening Quote Automated
     */
    OPENING_QUOTE_AUTOMATED('O'),

    /**
     * Regular Two Sided Open Quote Automated
     */
    REGULAR_TWO_SIDED_OPEN_QUOTE_AUTOMATED('R');

    private static final BboCond[] BY_WIRE = new BboCond[256];

    static {
        for (BboCond value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BboCond(char wire) {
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
    public static BboCond get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
