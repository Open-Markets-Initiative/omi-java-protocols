package omi.flyweights.eurex.t7.eti.fbe.v2_5.enums;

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
     * Value is incorrect (out of range) for this tag
     */
    VALUE_IS_INCORRECT(0x5L),

    /**
     * Decryption problem
     */
    DECRYPTION_PROBLEM(0x7L),

    /**
     * Invalid TemplateID
     */
    INVALID_MSG_ID(0xBL),

    /**
     * Incorrect NumInGroup count for repeating group
     */
    INCORRECT_NUM_IN_GROUP_COUNT(0x10L),

    /**
     * Other
     */
    OTHER(0x63L),

    /**
     * Throttle limit exceeded
     */
    THROTTLE_LIMIT_EXCEEDED(0x64L),

    /**
     * Exposure limit exceeded
     */
    EXPOSURE_LIMIT_EXCEEDED(0x65L),

    /**
     * Service temporarily not available
     */
    SERVICE_TEMPORARILY_NOT_AVAILABLE(0x66L),

    /**
     * Service not available
     */
    SERVICE_NOT_AVAILABLE(0x67L),

    /**
     * Result of transaction unknown
     */
    RESULT_OF_TRANSACTION_UNKNOWN(0x68L),

    /**
     * Error converting response or broadcast
     */
    OUTBOUND_CONVERSION_ERROR(0x69L),

    /**
     * Heartbeat violation error
     */
    HEARTBEAT_VIOLATION(0x98L),

    /**
     * Internal technical error
     */
    INTERNAL_TECHNICAL_ERROR(0xC8L),

    /**
     * Validation Error
     */
    VALIDATION_ERROR(0xD2L),

    /**
     * User already logged in
     */
    USER_ALREADY_LOGGED_IN(0xD3L),

    /**
     * Order not found
     */
    ORDER_NOT_FOUND(0x2710L),

    /**
     * Price not reasonable
     */
    PRICE_NOT_REASONABLE(0x2711L),

    /**
     * Duplicate Order (ClOrdID)
     */
    CLIENT_ORDER_ID_NOT_UNIQUE(0x2712L),

    /**
     * another quote activation request is pending for the same Product / Instrument Type / SessionID
     */
    QUOTE_ACTIVATION_IN_PROGRESS(0x2713L),

    /**
     * Book Order limit exceeded on BU level
     */
    BU_BOOK_ORDER_LIMIT_EXCEEDED(0x2714L),

    /**
     * Book Order limit exceeded on Session level
     */
    SESSION_BOOK_ORDER_LIMIT_EXCEEDED(0x2715L),

    /**
     * Throttle limit for creation of complex instrument exceeded
     */
    CREATE_CI_THROTTLE_EXCEEDED(0x271AL),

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
