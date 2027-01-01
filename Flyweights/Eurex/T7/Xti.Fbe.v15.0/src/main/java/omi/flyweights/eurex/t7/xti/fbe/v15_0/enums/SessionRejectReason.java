package omi.flyweights.eurex.t7.xti.fbe.v15_0.enums;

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
     * Stale request was not forwarded to T7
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
     * Gateway is standby
     */
    GATEWAY_IS_STANDBY(0xD8L),

    /**
     * Session login limit (per time interval) reached
     */
    SESSION_LOGIN_LIMIT_REACHED(0xD9L),

    /**
     * User Entitlement Data time out
     */
    USER_ENTITLEMENT_DATA_TIMEOUT(0xDFL),

    /**
     * Session limit reached (per PS Gateway and Business Unit)
     */
    PS_GATEWAY_SESSION_LIMIT_REACHED(0xE0L),

    /**
     * User login tries limit (per time interval) reached
     */
    USER_LOGIN_LIMIT_REACHED(0xE1L),

    /**
     * Limit of outstanding session/user logins reached (per Business Unit)
     */
    OUTSTANDING_LOGINS_BU_LIMIT_REACHED(0xE2L),

    /**
     * Limit of outstanding session/user logins reached (per Session)
     */
    OUTSTANDING_LOGINS_SESSION_LIMIT_REACHED(0xE3L),

    /**
     * Password timestamp not in grace period
     */
    PASSWORD_TIMESTAMP_NOT_IN_GRACE_PERIOD(0xE4L),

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
     * Order not accepted in Volatility Freeze
     */
    ORDER_NOT_ACCEPTED_IN_VOLATILITY_FREEZE(0x271CL),

    /**
     * Pretrade Risk Limit exceeded
     */
    PRETRADE_RISK_LIMIT_EXCEEDED(0x2720L),

    /**
     * Price exceeds extended price reasonability
     */
    PRICE_NOT_REASONABLE_EXTENDED(0x2727L),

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
