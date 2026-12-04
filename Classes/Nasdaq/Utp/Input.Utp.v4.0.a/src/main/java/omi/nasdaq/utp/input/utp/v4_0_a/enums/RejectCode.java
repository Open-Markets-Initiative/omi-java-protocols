package omi.nasdaq.utp.input.utp.v4_0_a.enums;

import java.util.Optional;

/**
 * Error Code for the First Diagnosed Error
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * Invalid Message Type
     */
    INVALID_MESSAGE_TYPE(1, "Invalid Message Type"),

    /**
     * Invalid Originating Participant
     */
    INVALID_ORIGINATING_PARTICIPANT(2, "Invalid Originating Participant"),

    /**
     * Missing Message Gap Detected
     */
    MISSING_MESSAGE_GAP_DETECTED(7, "Missing Message Gap Detected"),

    /**
     * System Not Open
     */
    SYSTEM_NOT_OPEN(11, "System Not Open"),

    /**
     * Unknown Security Id
     */
    UNKNOWN_SECURITY_ID(26, "Unknown Security Id"),

    /**
     * Invalid Trade Cancellation Type
     */
    INVALID_TRADE_CANCELLATION_TYPE(27, "Invalid Trade Cancellation Type"),

    /**
     * Invalid Price
     */
    INVALID_PRICE(28, "Invalid Price"),

    /**
     * Invalid Volume
     */
    INVALID_VOLUME(29, "Invalid Volume"),

    /**
     * Invalid Condition
     */
    INVALID_CONDITION(31, "Invalid Condition"),

    /**
     * Invalid Number Of Days Field
     */
    INVALID_NUMBER_OF_DAYS_FIELD(32, "Invalid Number Of Days Field"),

    /**
     * Invalid Execution Side
     */
    INVALID_EXECUTION_SIDE(33, "Invalid Execution Side"),

    /**
     * Security Halted
     */
    SECURITY_HALTED(36, "Security Halted"),

    /**
     * Invalid Message Format
     */
    INVALID_MESSAGE_FORMAT(37, "Invalid Message Format"),

    /**
     * Invalid Size
     */
    INVALID_SIZE(48, "Invalid Size"),

    /**
     * Invalid Date And Time
     */
    INVALID_DATE_AND_TIME(60, "Invalid Date And Time"),

    /**
     * Market Open Message Not Received
     */
    MARKET_OPEN_MESSAGE_NOT_RECEIVED(62, "Market Open Message Not Received"),

    /**
     * Invalid Mpid
     */
    INVALID_MPID(66, "Invalid Mpid"),

    /**
     * Invalid Finra Bbo Mpid
     */
    INVALID_FINRA_BBO_MPID(68, "Invalid Finra Bbo Mpid"),

    /**
     * Invalid Finra Bbo Price
     */
    INVALID_FINRA_BBO_PRICE(69, "Invalid Finra Bbo Price"),

    /**
     * Invalid Finra Bbo Size
     */
    INVALID_FINRA_BBO_SIZE(70, "Invalid Finra Bbo Size"),

    /**
     * Invalid Finra Bbo Cond
     */
    INVALID_FINRA_BBO_COND(71, "Invalid Finra Bbo Cond"),

    /**
     * Trade Doesnt Match
     */
    TRADE_DOESNT_MATCH(73, "Trade Doesnt Match"),

    /**
     * Participant Halted
     */
    PARTICIPANT_HALTED(75, "Participant Halted"),

    /**
     * Invalid Reversal Indicator
     */
    INVALID_REVERSAL_INDICATOR(76, "Invalid Reversal Indicator"),

    /**
     * Invalid Reason
     */
    INVALID_REASON(77, "Invalid Reason"),

    /**
     * Market Wide Halt
     */
    MARKET_WIDE_HALT(79, "Market Wide Halt"),

    /**
     * Invalid Retail Interest Indicator
     */
    INVALID_RETAIL_INTEREST_INDICATOR(80, "Invalid Retail Interest Indicator"),

    /**
     * Invalid Reporting Time
     */
    INVALID_REPORTING_TIME(82, "Invalid Reporting Time"),

    /**
     * Unsupported Message Version
     */
    UNSUPPORTED_MESSAGE_VERSION(83, "Unsupported Message Version"),

    /**
     * Originating Participant Not Allowed
     */
    ORIGINATING_PARTICIPANT_NOT_ALLOWED(84, "Originating Participant Not Allowed"),

    /**
     * Invalid Bbo Indicator
     */
    INVALID_BBO_INDICATOR(86, "Invalid Bbo Indicator"),

    /**
     * Invalid Trade Through Exempt Flag
     */
    INVALID_TRADE_THROUGH_EXEMPT_FLAG(87, "Invalid Trade Through Exempt Flag"),

    /**
     * Invalid Action
     */
    INVALID_ACTION(88, "Invalid Action"),

    /**
     * Action Not Allowed
     */
    ACTION_NOT_ALLOWED(89, "Action Not Allowed"),

    /**
     * Unexpected Trade Id
     */
    UNEXPECTED_TRADE_ID(92, "Unexpected Trade Id"),

    /**
     * Unexpected Trading Action Sequence
     */
    UNEXPECTED_TRADING_ACTION_SEQUENCE(93, "Unexpected Trading Action Sequence"),

    /**
     * Invalid Odd Level
     */
    INVALID_ODD_LEVEL(101, "Invalid Odd Level");

    private final int wire;

    private final String description;

    RejectCode(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<RejectCode> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(INVALID_MESSAGE_TYPE);
            case 2 -> Optional.of(INVALID_ORIGINATING_PARTICIPANT);
            case 7 -> Optional.of(MISSING_MESSAGE_GAP_DETECTED);
            case 11 -> Optional.of(SYSTEM_NOT_OPEN);
            case 26 -> Optional.of(UNKNOWN_SECURITY_ID);
            case 27 -> Optional.of(INVALID_TRADE_CANCELLATION_TYPE);
            case 28 -> Optional.of(INVALID_PRICE);
            case 29 -> Optional.of(INVALID_VOLUME);
            case 31 -> Optional.of(INVALID_CONDITION);
            case 32 -> Optional.of(INVALID_NUMBER_OF_DAYS_FIELD);
            case 33 -> Optional.of(INVALID_EXECUTION_SIDE);
            case 36 -> Optional.of(SECURITY_HALTED);
            case 37 -> Optional.of(INVALID_MESSAGE_FORMAT);
            case 48 -> Optional.of(INVALID_SIZE);
            case 60 -> Optional.of(INVALID_DATE_AND_TIME);
            case 62 -> Optional.of(MARKET_OPEN_MESSAGE_NOT_RECEIVED);
            case 66 -> Optional.of(INVALID_MPID);
            case 68 -> Optional.of(INVALID_FINRA_BBO_MPID);
            case 69 -> Optional.of(INVALID_FINRA_BBO_PRICE);
            case 70 -> Optional.of(INVALID_FINRA_BBO_SIZE);
            case 71 -> Optional.of(INVALID_FINRA_BBO_COND);
            case 73 -> Optional.of(TRADE_DOESNT_MATCH);
            case 75 -> Optional.of(PARTICIPANT_HALTED);
            case 76 -> Optional.of(INVALID_REVERSAL_INDICATOR);
            case 77 -> Optional.of(INVALID_REASON);
            case 79 -> Optional.of(MARKET_WIDE_HALT);
            case 80 -> Optional.of(INVALID_RETAIL_INTEREST_INDICATOR);
            case 82 -> Optional.of(INVALID_REPORTING_TIME);
            case 83 -> Optional.of(UNSUPPORTED_MESSAGE_VERSION);
            case 84 -> Optional.of(ORIGINATING_PARTICIPANT_NOT_ALLOWED);
            case 86 -> Optional.of(INVALID_BBO_INDICATOR);
            case 87 -> Optional.of(INVALID_TRADE_THROUGH_EXEMPT_FLAG);
            case 88 -> Optional.of(INVALID_ACTION);
            case 89 -> Optional.of(ACTION_NOT_ALLOWED);
            case 92 -> Optional.of(UNEXPECTED_TRADE_ID);
            case 93 -> Optional.of(UNEXPECTED_TRADING_ACTION_SEQUENCE);
            case 101 -> Optional.of(INVALID_ODD_LEVEL);
            default -> Optional.empty();
        };
    }
}
