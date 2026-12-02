package omi.flyweights.miax.pearloptions.topofmarket.mach.v1_0_b.enums;

/**
 * Valid Values: Please refer to Appendix A
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Regular
     */
    REGULAR(' '),

    /**
     * Cancel Of Trade Previously Reported Other Than As The Last Or Opening For The Particular Option
     */
    CANCEL_OF_TRADE('A'),

    /**
     * Trade That Is Late And Is Out Of Sequence
     */
    TRADE_THAT_IS_LATE_AND_IS_OUT_OF_SEQUENCE('B'),

    /**
     * Cancel Of The Last Reported Trade For The Particular Option
     */
    CANCEL_OF_THE_LAST_REPORTED_TRADE('C'),

    /**
     * Trade That Is Late And Is In Correct Sequence
     */
    TRADE_THAT_IS_LATE_AND_IS_IN_CORRECT_SEQUENCE('D'),

    /**
     * Cancel Of The First Opening Reported Trade For The Particular Option
     */
    CANCEL_OF_THE_FIRST_OPENING_REPORTED_TRADE('E'),

    /**
     * Trade That Is Late Report Of The Opening Trade And Is Out Of Sequence
     */
    TRADE_THAT_IS_LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_OUT_OF_SEQUENCE('F'),

    /**
     * Cancel Of The Only Reported Trade For The Particular Option
     */
    CANCEL_OF_THE_ONLY_REPORTED_TRADE('G'),

    /**
     * Trade That Is Late Report Of The Opening Trade And Is In Correct Sequence
     */
    TRADE_THAT_IS_LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_IN_CORRECT_SEQUENCE('H'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_I('I'),

    /**
     * Trade Due To Reopening Of An Option In Which Trading Has Been Previously Halted Process As A Regular Transaction
     */
    TRADE_DUE_TO_REOPENING_OF_AN_OPTION_IN_WHICH_TRADING_HAS_BEEN_PREVIOUSLY_HALTED('J'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_K('K'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_L('L'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_M('M'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_N('N'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_O('O'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_P('P'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_Q('Q'),

    /**
     * Trade Was The Execution Of An Order Which Was Stopped At A Price That Did Not Constitute A Trade Through On Another Market At The Time Of The Stop Process Like A Normal Transaction Except Dont Update Last
     */
    TRADE_WAS_THE_EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP('R'),

    /**
     * Trade Was The Execution Of An Order Identified As An Intermarket Sweep Order Iso
     */
    TRADE_WAS_THE_EXECUTION_OF_AN_ORDER_IDENTIFIED('S'),

    /**
     * Reserved For Future Use
     */
    RESERVED_FOR_FUTURE_USE_T('T'),

    /**
     * Trade That Is Trade Through Exempt The Trade Should Be Treated Like A Regular Sale
     */
    TRADE_THAT_IS_TRADE_THROUGH_EXEMPT('X');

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
