package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * See Appendix A for list of possible values. This is the corrected trade condition if that condition changed in a trade correction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Space = Regular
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
     * Trade was the execution of an order which was “stopped” at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don’t update “last”.
     */
    EXECUTION_OF_A_STOPPED_ORDER('R'),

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
     * Trade from Cross transaction on the exchange floor, including Customer to Customer Cross
     */
    FLOOR_CROSS('e'),

    /**
     * Trade from a Complex transaction that is not Complex stock-tied and does not involve legging
     */
    COMPLEX_NOT_STOCK_TIED_NO_LEGGING('f'),

    /**
     * Reserved for future use
     */
    RESERVED_G('g'),

    /**
     * Trade from a Complex Customer to Customer Cross or Complex QCC transaction that is not Complex stock-tied
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_OR_QCC_NOT_STOCK_TIED('h'),

    /**
     * Trade from Complex Cross transaction on the exchange floor, including Customer to Customer Cross, that is not Complex stock-tied
     */
    COMPLEX_FLOOR_CROSS_NOT_STOCK_TIED('i'),

    /**
     * Trade from a Complex legging transaction that is not Complex stock-tied
     */
    COMPLEX_LEGGING_NOT_STOCK_TIED('j'),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_K('k'),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_L('l'),

    /**
     * Trade from Complex Cross transaction on the exchange floor, that has legging occurred on the floor and not Complex stock-tied
     */
    COMPLEX_FLOOR_CROSS_LEGGING_NOT_STOCK_TIED('m'),

    /**
     * Trade from a Complex stock-tied transaction that does not involve legging
     */
    COMPLEX_STOCK_TIED_NO_LEGGING('n'),

    /**
     * Trade from Complex Customer to Customer Cross stock-tied or Complex QCC stock-tied transaction
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_OR_QCC_STOCK_TIED('o'),

    /**
     * Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that does not involve legging
     */
    COMPLEX_FLOOR_CROSS_STOCK_TIED_NO_LEGGING('p'),

    /**
     * Trade from a Complex stock-tied legging transaction
     */
    COMPLEX_STOCK_TIED_LEGGING('q'),

    /**
     * Reserved for future use
     */
    RESERVED_R('r'),

    /**
     * Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that has legging occurred on the floor
     */
    COMPLEX_FLOOR_CROSS_STOCK_TIED_LEGGING('s'),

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
