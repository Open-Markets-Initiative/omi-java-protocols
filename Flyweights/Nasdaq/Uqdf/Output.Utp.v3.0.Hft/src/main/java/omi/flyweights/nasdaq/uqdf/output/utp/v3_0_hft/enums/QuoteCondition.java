package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * Quote Condition Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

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
    REGULAR_TWO_SIDED_OPEN_QUOTE_AUTOMATED('R'),

    /**
     * Manual Bid And Ask Non Firm
     */
    MANUAL_BID_AND_ASK_NON_FIRM('U'),

    /**
     * Order Influx
     */
    ORDER_INFLUX('X'),

    /**
     * Automated Bid No Offer Or Automated Offer No Bid
     */
    AUTOMATED_BID_NO_OFFER_OR_AUTOMATED_OFFER_NO_BID('Y'),

    /**
     * No Open No Resume
     */
    NO_OPEN_NO_RESUME('Z'),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION('4');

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
