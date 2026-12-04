package omi.flyweights.nasdaq.utp.input.utp.v4_0_b.enums;

/**
 * Error Code for the First Diagnosed Error
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectCode {

    /**
     * Invalid Message Type
     */
    INVALID_MESSAGE_TYPE(1),

    /**
     * Invalid Originating Participant
     */
    INVALID_ORIGINATING_PARTICIPANT(2),

    /**
     * Missing Message Gap Detected
     */
    MISSING_MESSAGE_GAP_DETECTED(7),

    /**
     * System Not Open
     */
    SYSTEM_NOT_OPEN(11),

    /**
     * Unknown Security Id
     */
    UNKNOWN_SECURITY_ID(26),

    /**
     * Invalid Trade Cancellation Type
     */
    INVALID_TRADE_CANCELLATION_TYPE(27),

    /**
     * Invalid Price
     */
    INVALID_PRICE(28),

    /**
     * Invalid Volume
     */
    INVALID_VOLUME(29),

    /**
     * Invalid Condition
     */
    INVALID_CONDITION(31),

    /**
     * Invalid Number Of Days Field
     */
    INVALID_NUMBER_OF_DAYS_FIELD(32),

    /**
     * Invalid Execution Side
     */
    INVALID_EXECUTION_SIDE(33),

    /**
     * Security Halted
     */
    SECURITY_HALTED(36),

    /**
     * Invalid Message Format
     */
    INVALID_MESSAGE_FORMAT(37),

    /**
     * Invalid Size
     */
    INVALID_SIZE(48),

    /**
     * Invalid Date And Time
     */
    INVALID_DATE_AND_TIME(60),

    /**
     * Market Open Message Not Received
     */
    MARKET_OPEN_MESSAGE_NOT_RECEIVED(62),

    /**
     * Invalid Mpid
     */
    INVALID_MPID(66),

    /**
     * Invalid Finra Bbo Mpid
     */
    INVALID_FINRA_BBO_MPID(68),

    /**
     * Invalid Finra Bbo Price
     */
    INVALID_FINRA_BBO_PRICE(69),

    /**
     * Invalid Finra Bbo Size
     */
    INVALID_FINRA_BBO_SIZE(70),

    /**
     * Invalid Finra Bbo Cond
     */
    INVALID_FINRA_BBO_COND(71),

    /**
     * Trade Doesnt Match
     */
    TRADE_DOESNT_MATCH(73),

    /**
     * Participant Halted
     */
    PARTICIPANT_HALTED(75),

    /**
     * Invalid Reversal Indicator
     */
    INVALID_REVERSAL_INDICATOR(76),

    /**
     * Invalid Reason
     */
    INVALID_REASON(77),

    /**
     * Market Wide Halt
     */
    MARKET_WIDE_HALT(79),

    /**
     * Invalid Retail Interest Indicator
     */
    INVALID_RETAIL_INTEREST_INDICATOR(80),

    /**
     * Invalid Reporting Time
     */
    INVALID_REPORTING_TIME(82),

    /**
     * Unsupported Message Version
     */
    UNSUPPORTED_MESSAGE_VERSION(83),

    /**
     * Originating Participant Not Allowed
     */
    ORIGINATING_PARTICIPANT_NOT_ALLOWED(84),

    /**
     * Invalid Bbo Indicator
     */
    INVALID_BBO_INDICATOR(86),

    /**
     * Invalid Trade Through Exempt Flag
     */
    INVALID_TRADE_THROUGH_EXEMPT_FLAG(87),

    /**
     * Invalid Action
     */
    INVALID_ACTION(88),

    /**
     * Action Not Allowed
     */
    ACTION_NOT_ALLOWED(89),

    /**
     * Unexpected Trade Id
     */
    UNEXPECTED_TRADE_ID(92),

    /**
     * Unexpected Trading Action Sequence
     */
    UNEXPECTED_TRADING_ACTION_SEQUENCE(93),

    /**
     * Invalid Odd Level
     */
    INVALID_ODD_LEVEL(101);

    private static final RejectCode[] VALUES = values();

    private final int wire;

    RejectCode(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RejectCode get(int wire) {
        for (RejectCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
