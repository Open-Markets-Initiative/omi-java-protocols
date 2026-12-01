package omi.miax.miaxoptions.topofmarket.mach.v1_9.enums;

import java.util.Optional;

/**
 * Trade Condition Values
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
    CANCEL_OF_TRADE('A', "Cancel of Trade previously reported other than as the last or opening for the particular Option"),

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
     * * Reserved for future use *
     */
    RESERVED_I('I', "* Reserved for future use *"),

    /**
     * Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction.
     */
    REOPENING_OF_AN_OPTION('J', "Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction."),

    /**
     * * Reserved for future use *
     */
    RESERVED_K('K', "* Reserved for future use *"),

    /**
     * * Reserved for future use *
     */
    RESERVED_L('L', "* Reserved for future use *"),

    /**
     * * Reserved for future use *
     */
    RESERVED_M('M', "* Reserved for future use *"),

    /**
     * * Reserved for future use *
     */
    RESERVED_N('N', "* Reserved for future use *"),

    /**
     * * Reserved for future use *
     */
    RESERVED_O('O', "* Reserved for future use *"),

    /**
     * * Reserved for future use *
     */
    RESERVED_P('P', "* Reserved for future use *"),

    /**
     * * Reserved for future use *
     */
    RESERVED_Q('Q', "* Reserved for future use *"),

    /**
     * Trade was the execution of an order which was “stopped” at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don’t update “last”.
     */
    EXECUTION_OF_AN_ORDER_WHICH_WAS_STOPPED_AT_A_PRICE_THAT_DID_NOT_CONSTITUTE_A_TRADE_THROUGH_ON_ANOTHER_MARKET_AT_THE_TIME_OF_THE_STOP('R', "Trade was the execution of an order which was \u201Cstopped\u201D at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don\u2019t update \u201Clast\u201D."),

    /**
     * Trade was the execution of an order identified as an Intermarket Sweep Order(ISO).
     */
    EXECUTION_OF_AN_ISO_ORDER('S', "Trade was the execution of an order identified as an Intermarket Sweep Order(ISO)."),

    /**
     * * Reserved for future use *
     */
    RESERVED_T('T', "* Reserved for future use *"),

    /**
     * Trade that is Trade Through Exempt. The trade should be treated like a regular sale.
     */
    TRADE_THROUGH_EXEMPT('X', "Trade that is Trade Through Exempt. The trade should be treated like a regular sale.");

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
            case 'A' -> Optional.of(CANCEL_OF_TRADE);
            case 'B' -> Optional.of(LATE_AND_IS_OUT_OF_SEQUENCE);
            case 'C' -> Optional.of(CANCEL_OF_THE_LAST_REPORTED_TRADE);
            case 'D' -> Optional.of(LATE_AND_IS_IN_CORRECT_SEQUENCE);
            case 'E' -> Optional.of(CANCEL_OF_THE_FIRST_REPORTED_TRADE);
            case 'F' -> Optional.of(LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_OUT_OF_SEQUENCE);
            case 'G' -> Optional.of(CANCEL_OF_THE_ONLY_REPORTED_TRADE);
            case 'H' -> Optional.of(LATE_REPORT_OF_THE_OPENING_TRADE_AND_IS_IN_CORRECT_SEQUENCE);
            case 'I' -> Optional.of(RESERVED_I);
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
            default -> Optional.empty();
        };
    }
}
