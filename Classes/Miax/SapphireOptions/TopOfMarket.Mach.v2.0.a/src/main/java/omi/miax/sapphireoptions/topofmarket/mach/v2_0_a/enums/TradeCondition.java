package omi.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums;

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
     * Reserved for future use
     */
    RESERVED_L('L', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_M('M', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_N('N', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_O('O', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_P('P', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_Q('Q', "Reserved for future use"),

    /**
     * Trade was the execution of an order which was "stopped" at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don't update "last".
     */
    EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP('R', "Trade was the execution of an order which was \"stopped\" at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don't update \"last\"."),

    /**
     * Trade or floor trade was the execution of an order identified as an Intermarket Sweep Order (ISO).
     */
    EXECUTION_OF_AN_ISO_ORDER('S', "Trade or floor trade was the execution of an order identified as an Intermarket Sweep Order (ISO)."),

    /**
     * Reserved for future use
     */
    RESERVED_T('T', "Reserved for future use"),

    /**
     * Trade that is Trade Through Exempt. The trade should be treated like a regular sale.
     */
    TRADE_THROUGH_EXEMPT('X', "Trade that is Trade Through Exempt. The trade should be treated like a regular sale."),

    /**
     * Reserved for future use
     */
    RESERVED_A('a', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_B('b', "Reserved for future use"),

    /**
     * Trade from Customer to Customer Cross or QCC transaction
     */
    CUSTOMER_TO_CUSTOMER_CROSS_OR_QCC('c', "Trade from Customer to Customer Cross or QCC transaction"),

    /**
     * Reserved for future use
     */
    RESERVED_D('d', "Reserved for future use"),

    /**
     * Trade from Cross transaction on the exchange floor, including Customer to Customer Cross and QCC
     */
    CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR('e', "Trade from Cross transaction on the exchange floor, including Customer to Customer Cross and QCC"),

    /**
     * Trade from a Complex transaction that is not Complex stock-tied and does not involve legging
     */
    COMPLEX_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING('f', "Trade from a Complex transaction that is not Complex stock-tied and does not involve legging"),

    /**
     * Reserved for future use
     */
    RESERVED_G('g', "Reserved for future use"),

    /**
     * Trade from a Complex Customer to Customer Cross or Complex QCC transaction that is not Complex stock-tied
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_OR_COMPLEX_QCC_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED('h', "Trade from a Complex Customer to Customer Cross or Complex QCC transaction that is not Complex stock-tied"),

    /**
     * Trade from Complex Cross transaction on the exchange floor, including Customer to Customer Cross and QCC, that is not Complex stock-tied
     */
    COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_IS_NOT_COMPLEX_STOCK_TIED('i', "Trade from Complex Cross transaction on the exchange floor, including Customer to Customer Cross and QCC, that is not Complex stock-tied"),

    /**
     * Trade was the electronic execution from a Complex Cross transaction on the exchange floor that has legging occurred on the floor and not Complex stock-tied
     */
    ELECTRONIC_EXECUTION_FROM_COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR_AND_NOT_COMPLEX_STOCK_TIED('j', "Trade was the electronic execution from a Complex Cross transaction on the exchange floor that has legging occurred on the floor and not Complex stock-tied"),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_K('k', "Reserved for future use"),

    /**
     * Reserved for future use
     */
    RESERVED_LOWER_CASE_L('l', "Reserved for future use"),

    /**
     * Trade from Complex Cross transaction on the exchange floor, including Customer to Customer Cross and QCC, that has legging occurred on the floor and not Complex stock-tied
     */
    COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_INCLUDING_CUSTOMER_TO_CUSTOMER_CROSS_AND_QCC_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR_AND_NOT_COMPLEX_STOCK_TIED('m', "Trade from Complex Cross transaction on the exchange floor, including Customer to Customer Cross and QCC, that has legging occurred on the floor and not Complex stock-tied"),

    /**
     * Trade from a Complex stock-tied transaction that does not involve legging
     */
    COMPLEX_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING('n', "Trade from a Complex stock-tied transaction that does not involve legging"),

    /**
     * Trade from Complex Customer to Customer Cross stock-tied or Complex QCC stock-tied transaction
     */
    COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_STOCK_TIED_OR_COMPLEX_QCC_STOCK_TIED_TRANSACTION('o', "Trade from Complex Customer to Customer Cross stock-tied or Complex QCC stock-tied transaction"),

    /**
     * Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that does not involve legging
     */
    COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_DOES_NOT_INVOLVE_LEGGING('p', "Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that does not involve legging"),

    /**
     * Trade was the electronic execution from a Complex Cross stock-tied transaction on the exchange floor that has legging occurred on the floor
     */
    ELECTRONIC_EXECUTION_FROM_COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR('q', "Trade was the electronic execution from a Complex Cross stock-tied transaction on the exchange floor that has legging occurred on the floor"),

    /**
     * Reserved for future use
     */
    RESERVED_R('r', "Reserved for future use"),

    /**
     * Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that has legging occurred on the floor
     */
    COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_INCLUDING_CUSTOMER_TO_CUSTOMER_CROSS_AND_QCC_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR('s', "Trade from Complex Cross stock-tied transaction on the exchange floor, including Customer to Customer Cross and QCC, that has legging occurred on the floor"),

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
            case 'L' -> Optional.of(RESERVED_L);
            case 'M' -> Optional.of(RESERVED_M);
            case 'N' -> Optional.of(RESERVED_N);
            case 'O' -> Optional.of(RESERVED_O);
            case 'P' -> Optional.of(RESERVED_P);
            case 'Q' -> Optional.of(RESERVED_Q);
            case 'R' -> Optional.of(EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP);
            case 'S' -> Optional.of(EXECUTION_OF_AN_ISO_ORDER);
            case 'T' -> Optional.of(RESERVED_T);
            case 'X' -> Optional.of(TRADE_THROUGH_EXEMPT);
            case 'a' -> Optional.of(RESERVED_A);
            case 'b' -> Optional.of(RESERVED_B);
            case 'c' -> Optional.of(CUSTOMER_TO_CUSTOMER_CROSS_OR_QCC);
            case 'd' -> Optional.of(RESERVED_D);
            case 'e' -> Optional.of(CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR);
            case 'f' -> Optional.of(COMPLEX_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED_AND_DOES_NOT_INVOLVE_LEGGING);
            case 'g' -> Optional.of(RESERVED_G);
            case 'h' -> Optional.of(COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_OR_COMPLEX_QCC_TRANSACTION_THAT_IS_NOT_COMPLEX_STOCK_TIED);
            case 'i' -> Optional.of(COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_IS_NOT_COMPLEX_STOCK_TIED);
            case 'j' -> Optional.of(ELECTRONIC_EXECUTION_FROM_COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR_AND_NOT_COMPLEX_STOCK_TIED);
            case 'k' -> Optional.of(RESERVED_LOWER_CASE_K);
            case 'l' -> Optional.of(RESERVED_LOWER_CASE_L);
            case 'm' -> Optional.of(COMPLEX_CROSS_TRANSACTION_ON_THE_EXCHANGE_FLOOR_INCLUDING_CUSTOMER_TO_CUSTOMER_CROSS_AND_QCC_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR_AND_NOT_COMPLEX_STOCK_TIED);
            case 'n' -> Optional.of(COMPLEX_STOCK_TIED_TRANSACTION_THAT_DOES_NOT_INVOLVE_LEGGING);
            case 'o' -> Optional.of(COMPLEX_CUSTOMER_TO_CUSTOMER_CROSS_STOCK_TIED_OR_COMPLEX_QCC_STOCK_TIED_TRANSACTION);
            case 'p' -> Optional.of(COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_DOES_NOT_INVOLVE_LEGGING);
            case 'q' -> Optional.of(ELECTRONIC_EXECUTION_FROM_COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR);
            case 'r' -> Optional.of(RESERVED_R);
            case 's' -> Optional.of(COMPLEX_CROSS_STOCK_TIED_TRANSACTION_ON_THE_EXCHANGE_FLOOR_INCLUDING_CUSTOMER_TO_CUSTOMER_CROSS_AND_QCC_THAT_HAS_LEGGING_OCCURRED_ON_THE_FLOOR);
            case 't' -> Optional.of(RESERVED_LOWER_CASE_T);
            default -> Optional.empty();
        };
    }
}
