package omi.flyweights.eurex.t7.edci.fbe.v14_1.enums;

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
     * Decoding problem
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
     * Stale request was not forwarded to T7
     */
    EXPOSURE_LIMIT_EXCEEDED(0x65L),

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
     * Session login limit (per time interval) reached
     */
    SESSION_LOGIN_LIMIT_REACHED(0xD9L),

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
