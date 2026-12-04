package omi.flyweights.siac.opra.output.obi.v6_4_c.enums;

/**
 * Short Equity and Index Quote Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ShortEquityAndIndexQuoteMessageType {

    /**
     * Regular Trading
     */
    REGULAR_TRADING(' '),

    /**
     * Non-Firm Quote
     */
    NON_FIRM_QUOTE('F'),

    /**
     * Indicative Value
     */
    INDICATIVE_VALUE('I'),

    /**
     * Rotation
     */
    ROTATION('R'),

    /**
     * Trading Halted
     */
    TRADING_HALTED('T'),

    /**
     * Eligible for Automatic Execution
     */
    ELIGIBLE_FOR_AUTOMATIC_EXECUTION('A'),

    /**
     * Bid contains Customer Trading Interest
     */
    BID_CONTAINS_CUSTOMER_TRADING_INTEREST('B'),

    /**
     * Offer contains Customer Trading Interest
     */
    OFFER_CONTAINS_CUSTOMER_TRADING_INTEREST('O'),

    /**
     * Both Bid and Offer contain Customer Trading Interest
     */
    BOTH_BID_AND_OFFER_CONTAIN_CUSTOMER_TRADING_INTEREST('C'),

    /**
     * Offer side of Quote Not Firm; Bid Side Firm
     */
    OFFER_SIDE_OF_QUOTE_NOT_FIRM_BID_SIDE_FIRM('X'),

    /**
     * Bid Side of Quote Not Firm; Offer Side Firm
     */
    BID_SIDE_OF_QUOTE_NOT_FIRM_OFFER_SIDE_FIRM('Y');

    private static final ShortEquityAndIndexQuoteMessageType[] BY_WIRE = new ShortEquityAndIndexQuoteMessageType[256];

    static {
        for (ShortEquityAndIndexQuoteMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ShortEquityAndIndexQuoteMessageType(char wire) {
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
    public static ShortEquityAndIndexQuoteMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
