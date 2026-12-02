package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.enums;

/**
 * mDEntryType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MdEntryType {

    /**
     * Bid.
     */
    BID('0'),

    /**
     * Offer.
     */
    OFFER('1'),

    /**
     * Trade or Trade Summary or Last Trade Price.
     */
    TRADE('2'),

    /**
     * Index Value.
     */
    INDEX_VALUE('3'),

    /**
     * Opening Price.
     */
    OPENING_PRICE('4'),

    /**
     * Closing Price.
     */
    CLOSING_PRICE('5'),

    /**
     * Settlement Price.
     */
    SETTLEMENT_PRICE('6'),

    /**
     * Session High Price.
     */
    SESSION_HIGH_PRICE('7'),

    /**
     * Session Low Price.
     */
    SESSION_LOW_PRICE('8'),

    /**
     * Execution Statistics for related Trades.
     */
    EXECUTION_STATISTICS('9'),

    /**
     * Imbalance.
     */
    IMBALANCE('A'),

    /**
     * Trade Volume.
     */
    TRADE_VOLUME('B'),

    /**
     * Open Interest.
     */
    OPEN_INTEREST('C'),

    /**
     * Empty Book.
     */
    EMPTY_BOOK('J'),

    /**
     * Security Trading State / Phase.
     */
    SECURITY_TRADING_STATE_PHASE('c'),

    /**
     * Price band.
     */
    PRICE_BAND('g'),

    /**
     * Quantity band.
     */
    QUANTITY_BAND('h'),

    /**
     * Composite Underlying Price.
     */
    COMPOSITE_UNDERLYING_PRICE('D'),

    /**
     * Execution Summary for related Trades.
     */
    EXECUTION_SUMMARY('s'),

    /**
     * Volatility price.
     */
    VOLATILITY_PRICE('v'),

    /**
     * Trade busted by Market Supervision.
     */
    TRADE_BUST('u');

    private static final MdEntryType[] BY_WIRE = new MdEntryType[256];

    static {
        for (MdEntryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MdEntryType(char wire) {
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
    public static MdEntryType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
