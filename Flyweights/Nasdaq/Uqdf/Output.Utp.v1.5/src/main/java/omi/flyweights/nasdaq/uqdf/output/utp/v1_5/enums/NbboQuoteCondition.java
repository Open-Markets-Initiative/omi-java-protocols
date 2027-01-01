package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * NBBO Quote Condition
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NbboQuoteCondition {

    /**
     * Manual Ask automated Bid
     */
    MANUAL_ASK_AUTOMATED_BID('A'),

    /**
     * Manual Bid automated Ask
     */
    MANUAL_BID_AUTOMATED_ASK('B'),

    /**
     * Fast trading
     */
    FAST_TRADING('F'),

    /**
     * Manual Bid and Ask
     */
    MANUAL_BID_AND_ASK('H'),

    /**
     * Order imbalance
     */
    ORDER_IMBALANCE('I'),

    /**
     * Closed quote
     */
    CLOSED_QUOTE('L'),

    /**
     * Non firm quote
     */
    NON_FIRM_QUOTE('N'),

    /**
     * Opening quote automated
     */
    OPENING_QUOTE_AUTOMATED('O'),

    /**
     * Regular two sided open quote automated
     */
    REGULAR_TWO_SIDED_OPEN_QUOTE_AUTOMATED('R'),

    /**
     * Manual Bid and Ask non firm
     */
    MANUAL_BID_AND_ASK_NON_FIRM('U'),

    /**
     * Order influx
     */
    ORDER_INFLUX('X'),

    /**
     * Automated bid, no offer or automated offer, no bid
     */
    AUTOMATED_BID_NO_OFFER_OR_AUTOMATED_OFFER_NO_BID('Y'),

    /**
     * No open no resume
     */
    NO_OPEN_NO_RESUME('Z'),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION('4');

    private static final NbboQuoteCondition[] BY_WIRE = new NbboQuoteCondition[256];

    static {
        for (NbboQuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NbboQuoteCondition(char wire) {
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
    public static NbboQuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
