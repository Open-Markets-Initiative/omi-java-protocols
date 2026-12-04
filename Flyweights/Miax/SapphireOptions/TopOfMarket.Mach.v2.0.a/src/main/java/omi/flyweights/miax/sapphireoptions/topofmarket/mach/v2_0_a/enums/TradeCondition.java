package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums;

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
     * Reserved for future use
     */
    RESERVED_L('L'),

    /**
     * Reserved for future use
     */
    RESERVED_M('M'),

    /**
     * Reserved for future use
     */
    RESERVED_N('N'),

    /**
     * Reserved for future use
     */
    RESERVED_O('O'),

    /**
     * Reserved for future use
     */
    RESERVED_P('P'),

    /**
     * Reserved for future use
     */
    RESERVED_Q('Q'),

    /**
     * Trade was the execution of an order which was "stopped" at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don't update "last".
     */
    EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP('R'),

    /**
     * Trade or floor trade was the execution of an order identified as an Intermarket Sweep Order (ISO).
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
     * Reserved for future use
     */
    RESERVED_A('a'),

    /**
     * Reserved for future use
     */
    RESERVED_B('b'),

    /**
     * Trade from Customer to Customer Cross or QCC transaction
     */
    CUSTOMER_TO_CUSTOMER_CROSS_OR_QCC('c'),

    /**
     * Reserved for future use
     */
    RESERVED_D('d'),

    /**
     * Trade from Cross transaction on the exchange floor, including Customer to Customer Cross and QCC
     */
    CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR('e'),

    /**
     * Trade from a Complex transaction that is not Complex stock-tied and does not involve legging
     */
    COMPLEX_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING('f'),

    /**
     * Reserved for future use
     */
    RESERVED_G('g'),

    /**
     * Trade from a Complex Customer to Customer Cross or Complex QCC transaction that is not Complex stock-tied
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_OR_COMPLEX_QCC_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('h'),

    /**
     * Trade from Complex Cross transaction on the exchange floor, including Customer to Customer Cross and QCC, that is not Complex stock-tied
     */
    COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_IS_NOT_COMPLEX_STOCK_TIED('i'),

    /**
     * Trade was the electronic execution from a Complex Cross transaction on the exchange floor that has legging occurred on the floor and not Complex stock-tied
     */
    ELECTRONIC_EXECUTION_FROM_COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR_AND_NOT_COMPLEX_STOCK_TIED('j'),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_K('k'),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_L('l'),

    /**
     * Trade from Complex Cross transaction on the exchange floor, including Customer to Customer Cross and QCC, that has legging occurred on the floor and not Complex stock-tied
     */
    COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_INCLUDING_CUSTOMER_TO_CUSTOMER_CROSS_AND_QCC_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR_AND_NOT_COMPLEX_STOCK_TIED('m'),

    /**
     * Trade from a Complex stock-tied transaction that does not involve legging
     */
    COMPLEX_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('n'),

    /**
     * Trade from Complex Customer to Customer Cross stock-tied or Complex QCC stock-tied transaction
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_STOCK_TIED_OR_COMPLEX_QCC_STOCK_TIED_TRANSACTION('o'),

    /**
     * Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that does not involve legging
     */
    COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_DOES_NOT_INVOLVE_LEGGING('p'),

    /**
     * Trade was the electronic execution from a Complex Cross stock-tied transaction on the exchange floor that has legging occurred on the floor
     */
    ELECTRONIC_EXECUTION_FROM_COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR('q'),

    /**
     * Reserved for future use
     */
    RESERVED_R('r'),

    /**
     * Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that has legging occurred on the floor
     */
    COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_INCLUDING_CUSTOMER_TO_CUSTOMER_CROSS_AND_QCC_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR('s'),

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
