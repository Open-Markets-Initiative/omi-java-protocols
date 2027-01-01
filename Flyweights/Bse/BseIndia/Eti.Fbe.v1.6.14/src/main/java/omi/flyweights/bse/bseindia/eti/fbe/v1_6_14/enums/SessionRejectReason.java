package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the SessionRejectReason values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum SessionRejectReason {

    /**
     * Required Tag Missing
     */
    REQUIRED_TAG_MISSING(0x1L),

    /**
     * Value Is Incorrect
     */
    VALUE_IS_INCORRECT(0x5L),

    /**
     * Decryption Problem
     */
    DECRYPTION_PROBLEM(0x7L),

    /**
     * Invalid Msg ID
     */
    INVALID_MSG_ID(0xBL),

    /**
     * Incorrect Num In Group Count
     */
    INCORRECT_NUM_IN_GROUP_COUNT(0x10L),

    /**
     * Other
     */
    OTHER(0x63L),

    /**
     * Throttle Limit Exceeded
     */
    THROTTLE_LIMIT_EXCEEDED(0x64L),

    /**
     * Exposure Limit Exceeded
     */
    EXPOSURE_LIMIT_EXCEEDED(0x65L),

    /**
     * Service Temporarily Not Available
     */
    SERVICE_TEMPORARILY_NOT_AVAILABLE(0x66L),

    /**
     * Service Not Available
     */
    SERVICE_NOT_AVAILABLE(0x67L),

    /**
     * Result Of Transaction Unknown
     */
    RESULT_OF_TRANSACTION_UNKNOWN(0x68L),

    /**
     * Outbound Conversion Error
     */
    OUTBOUND_CONVERSION_ERROR(0x69L),

    /**
     * Heartbeat Violation
     */
    HEARTBEAT_VIOLATION(0x98L),

    /**
     * Internal Technical Error
     */
    INTERNAL_TECHNICAL_ERROR(0xC8L),

    /**
     * Validation Error
     */
    VALIDATION_ERROR(0xD2L),

    /**
     * User Already Logged In
     */
    USER_ALREADY_LOGGED_IN(0xD3L),

    /**
     * Order Not Found
     */
    ORDER_NOT_FOUND(0x2710L),

    /**
     * Price Not Reasonable
     */
    PRICE_NOT_REASONABLE(0x2711L),

    /**
     * Client Order ID Not Unique
     */
    CLIENT_ORDER_ID_NOT_UNIQUE(0x2712L),

    /**
     * BU Book Order Limit Exceeded
     */
    BU_BOOK_ORDER_LIMIT_EXCEEDED(0x2714L),

    /**
     * Session Book Order Limit Exceeded
     */
    SESSION_BOOK_ORDER_LIMIT_EXCEEDED(0x2715L),

    /**
     * Activity Timestamp Not Matched.
     */
    ACTIVITY_TIMESTAMP_NOT_MATCHED(0x2716L),

    /**
     * Price is out of LPP range.
     */
    PRICE_NOT_IN_LPP_RANGE(0x2718L),

    /**
     * No Value
     */
    NO_VALUE(0xFFFFFFFFL);

    private static final SessionRejectReason[] VALUES = values();

    private final long wire;

    SessionRejectReason(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SessionRejectReason get(long wire) {
        for (SessionRejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
