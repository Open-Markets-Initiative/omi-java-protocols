package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_m.enums;

/**
 * Settlement related conditions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NonDisplayedTradeTradeCond {

    /**
     * Outright Series Orderquote Trading Electronically With A Outright Series Cube Order Or Outright Series Cube Order Trading Electronically With Outright Series Cube Contra Order
     */
    OUTRIGHT_SERIES_ORDERQUOTE_TRADING_ELECTRONICALLY_WITH_A_OUTRIGHT_SERIES_CUBE_ORDER_OR_OUTRIGHT_SERIES_CUBE_ORDER_TRADING_ELECTRONICALLY_WITH_OUTRIGHT_SERIES_CUBE_CONTRA_ORDER('a'),

    /**
     * Trading Of An Outright Series Qcc Order Or Customer To Customer Cross Order
     */
    TRADING_OF_AN_OUTRIGHT_SERIES_QCC_ORDER_OR_CUSTOMER_TO_CUSTOMER_CROSS_ORDER('c'),

    /**
     * Outright Series Floor Trade
     */
    OUTRIGHT_SERIES_FLOOR_TRADE('e'),

    /**
     * All Outright Series Electronic Trades Excluding Away Market Executions That Were Not Part Of Certain Transactions
     */
    ALL_OUTRIGHT_SERIES_ELECTRONIC_TRADES_EXCLUDING_AWAY_MARKET_EXECUTIONS_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS('I'),

    /**
     * All Outright Series Trades Generated As Part Of An Intermarket Sweep Order
     */
    ALL_OUTRIGHT_SERIES_TRADES_GENERATED_AS_PART_OF_AN_INTERMARKET_SWEEP_ORDER('S'),

    /**
     * Transaction Is Being Reported Late But Is In The Correct Sequence
     */
    TRANSACTION_IS_BEING_REPORTED_LATE_BUT_IS_IN_THE_CORRECT_SEQUENCE('D'),

    /**
     * Complex Order Trades That Were Not Part Of Certain Transactions
     */
    COMPLEX_ORDER_TRADES_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS('f'),

    /**
     * Complex Order Trading Electronically With A Complex Cube Order Or Complex Cube Order Trading Electronically With Complex Cube Contra Order
     */
    COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_A_COMPLEX_CUBE_ORDER_OR_COMPLEX_CUBE_ORDER_TRADING_ELECTRONICALLY_WITH_COMPLEX_CUBE_CONTRA_ORDER('g'),

    /**
     * Trading Of A Complex Qcc Order Or Customer To Customer Cross Order
     */
    TRADING_OF_A_COMPLEX_QCC_ORDER_OR_CUSTOMER_TO_CUSTOMER_CROSS_ORDER('h'),

    /**
     * Complex Order To Complex Order Floor Trade
     */
    COMPLEX_ORDER_TO_COMPLEX_ORDER_FLOOR_TRADE('i'),

    /**
     * Complex Order Trading Electronically With The Outright Series Ordersquotes
     */
    COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_THE_OUTRIGHT_SERIES_ORDERSQUOTES('j'),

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
     * Late Report Of The Opening Trade In The Correct Sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_IN_THE_CORRECT_SEQUENCE('H'),

    /**
     * Late Report Of The Opening Trade Out Of Sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_OUT_OF_SEQUENCE('F'),

    /**
     * Transaction Is Being Reported Late And Is Out Of Sequence
     */
    TRANSACTION_IS_BEING_REPORTED_LATE_AND_IS_OUT_OF_SEQUENCE('B');

    private static final NonDisplayedTradeTradeCond[] BY_WIRE = new NonDisplayedTradeTradeCond[256];

    static {
        for (NonDisplayedTradeTradeCond value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NonDisplayedTradeTradeCond(char wire) {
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
    public static NonDisplayedTradeTradeCond get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
