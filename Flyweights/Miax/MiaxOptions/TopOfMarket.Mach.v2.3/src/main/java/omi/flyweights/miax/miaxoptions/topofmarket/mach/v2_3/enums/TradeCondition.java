package omi.flyweights.miax.miaxoptions.topofmarket.mach.v2_3.enums;

/**
 * Trade Condition Value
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
    CANCEL_OF_TRADE_PREVIOUSLY_REPORTED_OTHER_THAN_AS_THE_LAST_OR_OPENING('A'),

    /**
     * Trade That Is Late And Is Out Of Sequence
     */
    LATE_AND_IS_OUT_OF_SEQUENCE('B'),

    /**
     * Cancel Of The Last Reported Trade For The Particular Option
     */
    CANCEL_OF_THE_LAST_REPORTED_TRADE('C'),

    /**
     * Trade That Is Late And Is In Correct Sequence
     */
    LATE_AND_IS_IN_CORRECT_SEQUENCE('D'),

    /**
     * Cancel Of The First Opening Reported Trade For The Particular Option
     */
    CANCEL_OF_THE_FIRST_REPORTED_TRADE('E'),

    /**
     * Trade That Is Late Report Of The Opening Trade And Is Out Of Sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_OUT_OF_SEQUENCE('F'),

    /**
     * Cancel Of The Only Reported Trade For The Particular Option
     */
    CANCEL_OF_THE_ONLY_REPORTED_TRADE('G'),

    /**
     * Trade That Is Late Report Of The Opening Trade And Is In Correct Sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_IN_CORRECT_SEQUENCE('H'),

    /**
     * Reserved For Future Use
     */
    RESERVED_I('I'),

    /**
     * Trade Due To Reopening Of An Option In Which Trading Has Been Previously Halted Process As A Regular Transaction
     */
    REOPENING_OF_AN_OPTION('J'),

    /**
     * Reserved For Future Use
     */
    RESERVED_K('K'),

    /**
     * Transaction Represents A Trade In Two Options In The Same Class A Buy And A Sell In The Same Class Prefix Appears Solely For Information Process As A Regular Transaction
     */
    A_BUY_AND_A_SELL_IN_THE_SAME_CLASS('L'),

    /**
     * Transaction Represents A Trade In Two Options In The Same Class A Buy And A Sell In A Put And A Call Prefix Appears Solely For Information Process As A Regular Transaction
     */
    A_BUY_AND_A_SELL_IN_A_PUT_AND_A_CALL('M'),

    /**
     * Reserved For Future Use
     */
    RESERVED_N('N'),

    /**
     * Reserved For Future Use
     */
    RESERVED_O('O'),

    /**
     * Transaction Represents The Option Portion Of An Order Involving A Single Option Leg Buy Or Sell Of A Call Or Put And Stock Prefix Appears Solely For Information Process As A Regular Transaction
     */
    BUY_OR_SELL_OF_A_CALL_OR_PUT('P'),

    /**
     * Transaction Represents The Buying Of A Call And The Selling Of A Put For The Same Underlying Stock Or Index Prefix Appears Solely For Information Process As A Regular Transaction
     */
    BUY_OF_A_CALL_AND_A_SELL_OF_A_PUT_FOR_THE_SAME_UNDERLYING_STOCK_OR_INDEX('Q'),

    /**
     * Trade Was The Execution Of An Order Which Was Stopped At A Price That Did Not Constitute A Trade Through On Another Market At The Time Of The Stop Process Like A Normal Transaction Except Dont Update Last
     */
    EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP('R'),

    /**
     * Trade Was The Execution Of An Order Identified As An Intermarket Sweep Order Iso
     */
    EXECUTION_OF_AN_ISO_ORDER('S'),

    /**
     * Reserved For Future Use
     */
    RESERVED_T('T'),

    /**
     * Trade That Is Trade Through Exempt The Trade Should Be Treated Like A Regular Sale
     */
    TRADE_THROUGH_EXEMPT('X'),

    /**
     * Trade From A Paired Prime Transaction
     */
    PAIRED_PRIME('a'),

    /**
     * Reserved For Future Use
     */
    RESERVED_B('b'),

    /**
     * Trade From Prime Customer To Customer Cross Or Prime Qcc Transaction
     */
    PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_PRIME_QCC('c'),

    /**
     * Reserved For Future Use
     */
    RESERVED_D('d'),

    /**
     * Reserved For Future Use
     */
    RESERVED_E('e'),

    /**
     * Trade From A Complex Transaction That Is Not Complex Stocktied And Does Not Involve Legging
     */
    COMPLEX_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCKTIED_AND_DOES_NOT_INVOLVE_LEGGING('f'),

    /**
     * Trade From A Complex Prime Transaction That Is Not Complex Stocktied And Does Not Involve Legging
     */
    COMPLEX_PRIME_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCKTIED_AND_DOES_NOT_INVOLVE_LEGGING('g'),

    /**
     * Trade From A Complex Prime Customer To Customer Cross Or Complex Prime Qcc Transaction That Is Not Complex Stocktied
     */
    COMPLEX_PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_COMPLEX_PRIME_QCC_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCKTIED('h'),

    /**
     * Reserved For Future Use
     */
    RESERVED_LOWER_CASE_I('i'),

    /**
     * Trade From A Complex Legging Transaction That Is Not Complex Stocktied
     */
    COMPLEX_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCKTIED('j'),

    /**
     * Trade From A Complex Prime Stocktied Transaction That Does Not Involve Legging
     */
    COMPLEX_PRIME_STOCKTIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('k'),

    /**
     * Trade From A Complex Prime Legging Transaction That Is Not Complex Stocktied
     */
    COMPLEX_PRIME_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCKTIED('l'),

    /**
     * Reserved For Future Use
     */
    RESERVED_M('m'),

    /**
     * Trade From A Complex Stocktied Transaction That Does Not Involve Legging
     */
    COMPLEX_STOCKTIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('n'),

    /**
     * Trade From Complex Customer To Customer Cross Stocktied Or Complex Qcc Stocktied Transaction
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_STOCKTIED_OR_COMPLEX_QCC_STOCKTIED_TRANSACTION('o'),

    /**
     * Reserved For Future Use
     */
    RESERVED_P('p'),

    /**
     * Reserved For Future Use
     */
    RESERVED_Q('q'),

    /**
     * Reserved For Future Use
     */
    RESERVED_R('r'),

    /**
     * Reserved For Future Use
     */
    RESERVED_S('s'),

    /**
     * Reserved For Future Use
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
