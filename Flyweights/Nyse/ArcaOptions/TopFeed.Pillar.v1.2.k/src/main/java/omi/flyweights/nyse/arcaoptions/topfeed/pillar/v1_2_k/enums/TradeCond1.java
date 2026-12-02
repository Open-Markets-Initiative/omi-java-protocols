package omi.flyweights.nyse.arcaoptions.topfeed.pillar.v1_2_k.enums;

/**
 * Settlement related conditions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond1 {

    /**
     * Outright Series Cube Order Trade
     */
    OUTRIGHT_SERIES_CUBE_ORDER_TRADE('a'),

    /**
     * Outright Series Qcc Order Or Customer To Customer Cross Order
     */
    OUTRIGHT_SERIES_QCC_ORDER_OR_CUSTOMER_TO_CUSTOMER_CROSS_ORDER('c'),

    /**
     * Outright Series Floor Trade
     */
    OUTRIGHT_SERIES_FLOOR_TRADE('e'),

    /**
     * All Outright Series Electronic Trades
     */
    ALL_OUTRIGHT_SERIES_ELECTRONIC_TRADES('I'),

    /**
     * Intermarket Sweep Order
     */
    INTERMARKET_SWEEP_ORDER('S'),

    /**
     * Complex Order Trades Not Part Of Cubeqc Celectronic With Outright
     */
    COMPLEX_ORDER_TRADES_NOT_PART_OF_CUBEQC_CELECTRONIC_WITH_OUTRIGHT('f'),

    /**
     * Complex Cube Order Trade
     */
    COMPLEX_CUBE_ORDER_TRADE('g'),

    /**
     * Complex Qcc Order Or Customer To Customer Cross Order
     */
    COMPLEX_QCC_ORDER_OR_CUSTOMER_TO_CUSTOMER_CROSS_ORDER('h'),

    /**
     * Complex Order To Complex Order Floor Trade
     */
    COMPLEX_ORDER_TO_COMPLEX_ORDER_FLOOR_TRADE('i'),

    /**
     * Complex Order Trading Electronically With Outright Series
     */
    COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_OUTRIGHT_SERIES('j'),

    /**
     * Complex Order To Outright Series Order Floor Trade
     */
    COMPLEX_ORDER_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE('m'),

    /**
     * Complex Order With Stock To Complex Order With Stock Floor Trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_COMPLEX_ORDER_WITH_STOCK_FLOOR_TRADE('p'),

    /**
     * Complex Order With Stock To Outright Series Order Floor Trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE('s'),

    /**
     * Extended Hours Trade
     */
    EXTENDED_HOURS_TRADE('v'),

    /**
     * Late Report Of Opening Trade Correct Sequence
     */
    LATE_REPORT_OF_OPENING_TRADE_CORRECT_SEQUENCE('H'),

    /**
     * Late Report Of Opening Trade Out Of Sequence
     */
    LATE_REPORT_OF_OPENING_TRADE_OUT_OF_SEQUENCE('F'),

    /**
     * Transaction Reported Late Correct Sequence
     */
    TRANSACTION_REPORTED_LATE_CORRECT_SEQUENCE('D'),

    /**
     * Transaction Reported Late Out Of Sequence
     */
    TRANSACTION_REPORTED_LATE_OUT_OF_SEQUENCE('B');

    private static final TradeCond1[] BY_WIRE = new TradeCond1[256];

    static {
        for (TradeCond1 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond1(char wire) {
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
    public static TradeCond1 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
