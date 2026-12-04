package omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_5_a.enums;

/**
 * Trade Condition Values. Please refer to Appendix A.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Regular
     */
    REGULAR(' '),

    /**
     * Cancel of Trade previously reported other than as the last or opening for the particular Option
     */
    CANCEL_OF_TRADE_PREVIOUSLY_REPORTED_OTHER_THAN_AS_THE_LAST_OR_OPENING('A'),

    /**
     * Trade that is Late and is out of sequence
     */
    LATE_AND_IS_OUT_OF_SEQUENCE('B'),

    /**
     * Cancel of the last reported Trade for the particular Option
     */
    CANCEL_OF_THE_LAST_REPORTED_TRADE('C'),

    /**
     * Trade that is Late and is in correct sequence
     */
    LATE_AND_IS_IN_CORRECT_SEQUENCE('D'),

    /**
     * Cancel of the first (opening) reported Trade for the particular Option
     */
    CANCEL_OF_THE_FIRST_REPORTED_TRADE('E'),

    /**
     * Trade that is late report of the opening trade and is out of sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_OUT_OF_SEQUENCE('F'),

    /**
     * Cancel of the only reported Trade for the particular Option
     */
    CANCEL_OF_THE_ONLY_REPORTED_TRADE('G'),

    /**
     * Trade that is late report of the opening trade and is in correct sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_IN_CORRECT_SEQUENCE('H'),

    /**
     * Auto
     */
    AUTO('I'),

    /**
     * Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction.
     */
    REOPENING_OF_AN_OPTION('J'),

    /**
     * Reserved for future use
     */
    RESERVED_K('K'),

    /**
     * Transaction represents a trade in two options in the same class (a buy and a sell in the same class). Prefix appears solely for information; process as a regular transaction.
     */
    A_BUY_AND_A_SELL_IN_THE_SAME_CLASS('L'),

    /**
     * Transaction represents a trade in two options in the same class (a buy and a sell in a put and a call). Prefix appears solely for information; process as a regular transaction.
     */
    A_BUY_AND_A_SELL_IN_A_PUT_AND_A_CALL('M'),

    /**
     * Reserved for future use
     */
    RESERVED_N('N'),

    /**
     * Reserved for future use
     */
    RESERVED_O('O'),

    /**
     * Transaction represents the option portion of an order involving a single option leg (buy or sell of a call or put) and stock. Prefix appears solely for information: process as a regular transaction
     */
    BUY_OR_SELL_OF_A_CALL_OR_PUT('P'),

    /**
     * Transaction represents the buying of a call and the selling of a put for the same underlying stock or index. Prefix appears solely for information; process as a regular transaction
     */
    BUY_OF_A_CALL_AND_A_SELL_OF_A_PUT_FOR_THE_SAME_UNDERLYING_STOCK_OR_INDEX('Q'),

    /**
     * Trade was the execution of an order which was "stopped" at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don't update "last".
     */
    EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP('R'),

    /**
     * Trade was the execution of an order identified as an Intermarket Sweep Order (ISO).
     */
    EXECUTION_OF_AN_ISO_ORDER('S'),

    /**
     * Reserved for future use
     */
    RESERVED_T('T'),

    /**
     * Trade that is Trade Through Exempt. The trade should be treated like a regular sale.
     */
    TRADE_THROUGH_EXEMPT('X'),

    /**
     * Trade from a Paired PRIME transaction (non-ISO)
     */
    PAIRED_PRIME('a'),

    /**
     * Trade from a ISO Paired PRIME transaction
     */
    ISO_PAIRED_PRIME('b'),

    /**
     * Trade from PRIME Customer to Customer Cross or PRIME QCC transaction
     */
    PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_PRIME_QCC('c'),

    /**
     * Reserved for future use
     */
    RESERVED_D('d'),

    /**
     * Reserved for future use
     */
    RESERVED_E('e'),

    /**
     * Trade from a Complex transaction that is not Complex stock-tied and does not involve legging
     */
    COMPLEX_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING('f'),

    /**
     * Trade from a Complex PRIME transaction that is not Complex stock-tied and does not involve legging
     */
    COMPLEX_PRIME_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING('g'),

    /**
     * Trade from a Complex PRIME Customer to Customer Cross or Complex PRIME QCC transaction that is not Complex stock-tied
     */
    COMPLEX_PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_COMPLEX_PRIME_QCC_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('h'),

    /**
     * Reserved for future use
     */
    RESERVED_I('i'),

    /**
     * Trade from a Complex legging transaction that is not Complex stock-tied
     */
    COMPLEX_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('j'),

    /**
     * Trade from a Complex PRIME stock-tied transaction that does not involve legging
     */
    COMPLEX_PRIME_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('k'),

    /**
     * Trade from a Complex PRIME legging transaction that is not Complex stock-tied
     */
    COMPLEX_PRIME_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('l'),

    /**
     * Reserved for future use
     */
    RESERVED_M('m'),

    /**
     * Trade from a Complex stock-tied transaction that does not involve legging
     */
    COMPLEX_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('n'),

    /**
     * Trade from Complex Customer to Customer Cross stock-tied or Complex QCC stock-tied transaction
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_STOCK_TIED_OR_COMPLEX_QCC_STOCK_TIED_TRANSACTION('o'),

    /**
     * Reserved for future use
     */
    RESERVED_P('p'),

    /**
     * Reserved for future use
     */
    RESERVED_Q('q'),

    /**
     * Reserved for future use
     */
    RESERVED_R('r'),

    /**
     * Reserved for future use
     */
    RESERVED_S('s'),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_T('t');

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCondition(char wire) {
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
    public static TradeCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
