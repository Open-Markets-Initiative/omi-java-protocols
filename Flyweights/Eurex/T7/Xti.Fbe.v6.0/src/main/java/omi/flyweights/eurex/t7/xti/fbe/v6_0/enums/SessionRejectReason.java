package omi.flyweights.eurex.t7.xti.fbe.v6_0.enums;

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
     * Session Gateway assignment expired
     */
    SESSION_GATEWAY_ASSIGNMENT_EXPIRED(0xD6L),

    /**
     * Gateway not reserved to Session
     */
    GATEWAY_NOT_RESERVED_TO_SESSION(0xD7L),

    /**
     * Login to a Standby Gateway
     */
    GATEWAY_IS_STANDBY(0xD8L),

    /**
     * Number of Session Logins exceeds limit
     */
    SESSION_LOGIN_LIMIT_REACHED(0xD9L),

    /**
     * Order Management request for for a partition that is not reachable by the HF Gateway
     */
    PARTITION_NOT_REACHABLE_BY_HF_GATEWAY(0xDAL),

    /**
     * Order Management request for for a partition that is not reachable by the PS Gateway
     */
    PARTITION_NOT_REACHABLE_BY_PS_GATEWAY(0xDBL),

    /**
     * No Gateway available
     */
    NO_GATEWAY_AVAILABLE(0xDEL),

    /**
     * User Entitlement Data time out
     */
    USER_ENTITLEMENT_DATA_TIMEOUT(0xDFL),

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
     * Stop buy price not reasonable
     */
    STOP_BID_PRICE_NOT_REASONABLE(0x2716L),

    /**
     * Stop sell price not reasonable
     */
    STOP_ASK_PRICE_NOT_REASONABLE(0x2717L),

    /**
     * GFD order is not executable on current business day
     */
    ORDER_NOT_EXECUTABLE_WITHIN_VALIDITY(0x2718L),

    /**
     * BOC order rejected in state other than cont.
     */
    INVALID_TRADING_RESTRICTION_FOR_INSTRUMENT_STATE(0x2719L),

    /**
     * Order maintenance not allowed in current state
     */
    TRANSACTION_NOT_ALLOWED_IN_CURRENT_STATE(0x271BL),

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
