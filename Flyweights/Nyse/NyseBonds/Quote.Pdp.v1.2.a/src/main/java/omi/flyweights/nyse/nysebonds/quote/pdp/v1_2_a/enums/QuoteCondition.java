package omi.flyweights.nyse.nysebonds.quote.pdp.v1_2_a.enums;

/**
 * The condition of the quote. Nyse Arca will only send quote condition R.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * Slow On Ask Side
     */
    SLOW_ON_ASK_SIDE('A'),

    /**
     * Slow On Bid Side
     */
    SLOW_ON_BID_SIDE('B'),

    /**
     * Closing
     */
    CLOSING('C'),

    /**
     * Slow On The Bid Due To An Lrp Or Gap Quote
     */
    SLOW_ON_THE_BID_DUE_TO_AN_LRP_OR_GAP_QUOTE('E'),

    /**
     * Slow On The Ask Due To An Lrp Or Gap Quote
     */
    SLOW_ON_THE_ASK_DUE_TO_AN_LRP_OR_GAP_QUOTE('F'),

    /**
     * Slow On Both Ask And Bid
     */
    SLOW_ON_BOTH_ASK_AND_BID('H'),

    /**
     * Non Firm Quote
     */
    NON_FIRM_QUOTE('N'),

    /**
     * Opening Quote
     */
    OPENING_QUOTE('O'),

    /**
     * Regular Quote
     */
    REGULAR_QUOTE('R'),

    /**
     * Slow On The Bid And Ask Due To An Lrp Or Gap Quote
     */
    SLOW_ON_THE_BID_AND_ASK_DUE_TO_AN_LRP_OR_GAP_QUOTE('U'),

    /**
     * Slow On The Bid And Ask Due To A Set Slow List
     */
    SLOW_ON_THE_BID_AND_ASK_DUE_TO_A_SET_SLOW_LIST('W');

    private static final QuoteCondition[] BY_WIRE = new QuoteCondition[256];

    static {
        for (QuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteCondition(char wire) {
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
    public static QuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
