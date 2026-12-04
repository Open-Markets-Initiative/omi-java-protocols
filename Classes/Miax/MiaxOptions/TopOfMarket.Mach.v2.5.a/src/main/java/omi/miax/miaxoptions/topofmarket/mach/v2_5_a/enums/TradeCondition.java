package omi.miax.miaxoptions.topofmarket.mach.v2_5_a.enums;

import java.util.Optional;

/**
 * Trade Condition Values. Please refer to Appendix A.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Regular
     */
    REGULAR(' ', "Regular"),

    /**
     * Cancel of Trade previously reported other than as the last or opening for the particular Option
     */
    CANCEL_OF_TRADE_PREVIOUSLY_REPORTED_OTHER_THAN_AS_THE_LAST_OR_OPENING('A', "Cancel of Trade previously reported other than as the last or opening for the particular Option"),

    /**
     * Trade that is Late and is out of sequence
     */
    LATE_AND_IS_OUT_OF_SEQUENCE('B', "Trade that is Late and is out of sequence"),

    /**
     * Cancel of the last reported Trade for the particular Option
     */
    CANCEL_OF_THE_LAST_REPORTED_TRADE('C', "Cancel of the last reported Trade for the particular Option"),

    /**
     * Trade that is Late and is in correct sequence
     */
    LATE_AND_IS_IN_CORRECT_SEQUENCE('D', "Trade that is Late and is in correct sequence"),

    /**
     * Cancel of the first (opening) reported Trade for the particular Option
     */
    CANCEL_OF_THE_FIRST_REPORTED_TRADE('E', "Cancel of the first (opening) reported Trade for the particular Option"),

    /**
     * Trade that is late report of the opening trade and is out of sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_OUT_OF_SEQUENCE('F', "Trade that is late report of the opening trade and is out of sequence"),

    /**
     * Cancel of the only reported Trade for the particular Option
     */
    CANCEL_OF_THE_ONLY_REPORTED_TRADE('G', "Cancel of the only reported Trade for the particular Option"),

    /**
     * Trade that is late report of the opening trade and is in correct sequence
     */
    LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_IN_CORRECT_SEQUENCE('H', "Trade that is late report of the opening trade and is in correct sequence"),

    /**
     * Auto
     */
    AUTO('I', "Auto"),

    /**
     * Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction.
     */
    REOPENING_OF_AN_OPTION('J', "Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction."),

    /**
     * Reserved for future use
     */
    RESERVED_K('K', "Reserved for future use"),

    /**
     * Transaction represents a trade in two options in the same class (a buy and a sell in the same class). Prefix appears solely for information; process as a regular transaction.
     */
    A_BUY_AND_A_SELL_IN_THE_SAME_CLASS('L', "Transaction represents a trade in two options in the same class (a buy and a sell in the same class). Prefix appears solely for information; process as a regular transaction."),

    /**
     * Transaction represents a trade in two options in the same class (a buy and a sell in a put and a call). Prefix appears solely for information; process as a regular transaction.
     */
    A_BUY_AND_A_SELL_IN_A_PUT_AND_A_CALL('M', "Transaction represents a trade in two options in the same class (a buy and a sell in a put and a call). Prefix appears solely for information; process as a regular transaction."),

    /**
     * Reserved for future use
     */
    RESERVED_N('N', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_O('O', "Reserved for future use"),

    /**
     * Transaction represents the option portion of an order involving a single option leg (buy or sell of a call or put) and stock. Prefix appears solely for information: process as a regular transaction
     */
    BUY_OR_SELL_OF_A_CALL_OR_PUT('P', "Transaction represents the option portion of an order involving a single option leg (buy or sell of a call or put) and stock. Prefix appears solely for information: process as a regular transaction"),

    /**
     * Transaction represents the buying of a call and the selling of a put for the same underlying stock or index. Prefix appears solely for information; process as a regular transaction
     */
    BUY_OF_A_CALL_AND_A_SELL_OF_A_PUT_FOR_THE_SAME_UNDERLYING_STOCK_OR_INDEX('Q', "Transaction represents the buying of a call and the selling of a put for the same underlying stock or index. Prefix appears solely for information; process as a regular transaction"),

    /**
     * Trade was the execution of an order which was "stopped" at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don't update "last".
     */
    EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP('R', "Trade was the execution of an order which was \"stopped\" at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don't update \"last\"."),

    /**
     * Trade was the execution of an order identified as an Intermarket Sweep Order (ISO).
     */
    EXECUTION_OF_AN_ISO_ORDER('S', "Trade was the execution of an order identified as an Intermarket Sweep Order (ISO)."),

    /**
     * Reserved for future use
     */
    RESERVED_T('T', "Reserved for future use"),

    /**
     * Trade that is Trade Through Exempt. The trade should be treated like a regular sale.
     */
    TRADE_THROUGH_EXEMPT('X', "Trade that is Trade Through Exempt. The trade should be treated like a regular sale."),

    /**
     * Trade from a Paired PRIME transaction (non-ISO)
     */
    PAIRED_PRIME('a', "Trade from a Paired PRIME transaction (non-ISO)"),

    /**
     * Trade from a ISO Paired PRIME transaction
     */
    ISO_PAIRED_PRIME('b', "Trade from a ISO Paired PRIME transaction"),

    /**
     * Trade from PRIME Customer to Customer Cross or PRIME QCC transaction
     */
    PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_PRIME_QCC('c', "Trade from PRIME Customer to Customer Cross or PRIME QCC transaction"),

    /**
     * Reserved for future use
     */
    RESERVED_D('d', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_E('e', "Reserved for future use"),

    /**
     * Trade from a Complex transaction that is not Complex stock-tied and does not involve legging
     */
    COMPLEX_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING('f', "Trade from a Complex transaction that is not Complex stock-tied and does not involve legging"),

    /**
     * Trade from a Complex PRIME transaction that is not Complex stock-tied and does not involve legging
     */
    COMPLEX_PRIME_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING('g', "Trade from a Complex PRIME transaction that is not Complex stock-tied and does not involve legging"),

    /**
     * Trade from a Complex PRIME Customer to Customer Cross or Complex PRIME QCC transaction that is not Complex stock-tied
     */
    COMPLEX_PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_COMPLEX_PRIME_QCC_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('h', "Trade from a Complex PRIME Customer to Customer Cross or Complex PRIME QCC transaction that is not Complex stock-tied"),

    /**
     * Reserved for future use
     */
    RESERVED_I('i', "Reserved for future use"),

    /**
     * Trade from a Complex legging transaction that is not Complex stock-tied
     */
    COMPLEX_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('j', "Trade from a Complex legging transaction that is not Complex stock-tied"),

    /**
     * Trade from a Complex PRIME stock-tied transaction that does not involve legging
     */
    COMPLEX_PRIME_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('k', "Trade from a Complex PRIME stock-tied transaction that does not involve legging"),

    /**
     * Trade from a Complex PRIME legging transaction that is not Complex stock-tied
     */
    COMPLEX_PRIME_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('l', "Trade from a Complex PRIME legging transaction that is not Complex stock-tied"),

    /**
     * Reserved for future use
     */
    RESERVED_M('m', "Reserved for future use"),

    /**
     * Trade from a Complex stock-tied transaction that does not involve legging
     */
    COMPLEX_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('n', "Trade from a Complex stock-tied transaction that does not involve legging"),

    /**
     * Trade from Complex Customer to Customer Cross stock-tied or Complex QCC stock-tied transaction
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_STOCK_TIED_OR_COMPLEX_QCC_STOCK_TIED_TRANSACTION('o', "Trade from Complex Customer to Customer Cross stock-tied or Complex QCC stock-tied transaction"),

    /**
     * Reserved for future use
     */
    RESERVED_P('p', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_Q('q', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_R('r', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_S('s', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_T('t', "Reserved for future use");

    private final char wire;

    private final String description;

    TradeCondition(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TradeCondition> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(REGULAR);
            case 'A' -> Optional.of(CANCEL_OF_TRADE_PREVIOUSLY_REPORTED_OTHER_THAN_AS_THE_LAST_OR_OPENING);
            case 'B' -> Optional.of(LATE_AND_IS_OUT_OF_SEQUENCE);
            case 'C' -> Optional.of(CANCEL_OF_THE_LAST_REPORTED_TRADE);
            case 'D' -> Optional.of(LATE_AND_IS_IN_CORRECT_SEQUENCE);
            case 'E' -> Optional.of(CANCEL_OF_THE_FIRST_REPORTED_TRADE);
            case 'F' -> Optional.of(LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_OUT_OF_SEQUENCE);
            case 'G' -> Optional.of(CANCEL_OF_THE_ONLY_REPORTED_TRADE);
            case 'H' -> Optional.of(LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_IN_CORRECT_SEQUENCE);
            case 'I' -> Optional.of(AUTO);
            case 'J' -> Optional.of(REOPENING_OF_AN_OPTION);
            case 'K' -> Optional.of(RESERVED_K);
            case 'L' -> Optional.of(A_BUY_AND_A_SELL_IN_THE_SAME_CLASS);
            case 'M' -> Optional.of(A_BUY_AND_A_SELL_IN_A_PUT_AND_A_CALL);
            case 'N' -> Optional.of(RESERVED_N);
            case 'O' -> Optional.of(RESERVED_O);
            case 'P' -> Optional.of(BUY_OR_SELL_OF_A_CALL_OR_PUT);
            case 'Q' -> Optional.of(BUY_OF_A_CALL_AND_A_SELL_OF_A_PUT_FOR_THE_SAME_UNDERLYING_STOCK_OR_INDEX);
            case 'R' -> Optional.of(EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP);
            case 'S' -> Optional.of(EXECUTION_OF_AN_ISO_ORDER);
            case 'T' -> Optional.of(RESERVED_T);
            case 'X' -> Optional.of(TRADE_THROUGH_EXEMPT);
            case 'a' -> Optional.of(PAIRED_PRIME);
            case 'b' -> Optional.of(ISO_PAIRED_PRIME);
            case 'c' -> Optional.of(PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_PRIME_QCC);
            case 'd' -> Optional.of(RESERVED_D);
            case 'e' -> Optional.of(RESERVED_E);
            case 'f' -> Optional.of(COMPLEX_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING);
            case 'g' -> Optional.of(COMPLEX_PRIME_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING);
            case 'h' -> Optional.of(COMPLEX_PRIME_CUSTOMER_TO_CUSTOMER_CROSS_OR_COMPLEX_PRIME_QCC_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED);
            case 'i' -> Optional.of(RESERVED_I);
            case 'j' -> Optional.of(COMPLEX_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED);
            case 'k' -> Optional.of(COMPLEX_PRIME_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING);
            case 'l' -> Optional.of(COMPLEX_PRIME_LEGGING_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED);
            case 'm' -> Optional.of(RESERVED_M);
            case 'n' -> Optional.of(COMPLEX_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING);
            case 'o' -> Optional.of(COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_STOCK_TIED_OR_COMPLEX_QCC_STOCK_TIED_TRANSACTION);
            case 'p' -> Optional.of(RESERVED_P);
            case 'q' -> Optional.of(RESERVED_Q);
            case 'r' -> Optional.of(RESERVED_R);
            case 's' -> Optional.of(RESERVED_S);
            case 't' -> Optional.of(RESERVED_LOWER_CASE_T);
            default -> Optional.empty();
        };
    }
}
