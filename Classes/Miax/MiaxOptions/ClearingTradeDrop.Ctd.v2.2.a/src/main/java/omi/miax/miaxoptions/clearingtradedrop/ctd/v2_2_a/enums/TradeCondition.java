package omi.miax.miaxoptions.clearingtradedrop.ctd.v2_2_a.enums;

import java.util.Optional;

/**
 * See Appendix A for list of possible values. This is the corrected trade condition if that condition changed in a trade correction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCondition {

    /**
     * Space = Regular
     */
    REGULAR(' ', "Space = Regular"),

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
     * Reserved for future use
     */
    RESERVED_I('I', "Reserved for future use"),

    /**
     * Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction.
     */
    REOPENING_OF_AN_OPTION('J', "Trade due to reopening of an Option in which trading has been previously halted; process as a regular transaction."),

    /**
     * Reserved for future use
     */
    RESERVED_K('K', "Reserved for future use"),

    /**
     * Transaction represents a trade in two options in the same class
     */
    TWO_OPTIONS_IN_THE_SAME_CLASS('L', "Transaction represents a trade in two options in the same class"),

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
     * Transaction represents the option or stock portion of an order involving a single option leg (buy or sell of a call or put) and stock. Prefix appears solely for information: process as a regular transaction.
     */
    OPTION_OR_STOCK_PORTION_OF_A_STOCK_TIED_ORDER('P', "Transaction represents the option or stock portion of an order involving a single option leg (buy or sell of a call or put) and stock. Prefix appears solely for information: process as a regular transaction."),

    /**
     * Transaction represents the buying of a call and the selling of a put for the same underlying stock or index. Prefix appears solely for information; process as a regular transaction.
     */
    BUY_OF_A_CALL_AND_SELL_OF_A_PUT('Q', "Transaction represents the buying of a call and the selling of a put for the same underlying stock or index. Prefix appears solely for information; process as a regular transaction."),

    /**
     * Trade was the execution of an order which was “stopped” at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don’t update “last”.
     */
    EXECUTION_OF_A_STOPPED_ORDER('R', "Trade was the execution of an order which was \u201Cstopped\u201D at a price that did not constitute a Trade-Through on another market at the time of the stop. Process like a normal transaction except don\u2019t update \u201Clast\u201D."),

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
            case 'A' -> Optional.of(CANCEL_OF_TRADE_PREVIOUSLY_REPORTED_OTHER_THAN_AS_THE_LAST_OR_OPENING);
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
            case 'L' -> Optional.of(TWO_OPTIONS_IN_THE_SAME_CLASS);
            case 'M' -> Optional.of(A_BUY_AND_A_SELL_IN_A_PUT_AND_A_CALL);
            case 'N' -> Optional.of(RESERVED_N);
            case 'O' -> Optional.of(RESERVED_O);
            case 'P' -> Optional.of(OPTION_OR_STOCK_PORTION_OF_A_STOCK_TIED_ORDER);
            case 'Q' -> Optional.of(BUY_OF_A_CALL_AND_SELL_OF_A_PUT);
            case 'R' -> Optional.of(EXECUTION_OF_A_STOPPED_ORDER);
            case 'S' -> Optional.of(EXECUTION_OF_AN_ISO_ORDER);
            case 'T' -> Optional.of(RESERVED_T);
            case 'X' -> Optional.of(TRADE_THROUGH_EXEMPT);
            default -> Optional.empty();
        };
    }
}
