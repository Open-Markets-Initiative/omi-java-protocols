package omi.flyweights.neeq.neeqsecurities.tcpmarketdata.bjsebinary.v1_1.enums;

/**
 * Session status at logout
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SessionStatus {

    /**
     * Session Active
     */
    SESSION_ACTIVE(0),

    /**
     * Session Password Changed
     */
    SESSION_PASSWORD_CHANGED(1),

    /**
     * Session Password Due To Expire
     */
    SESSION_PASSWORD_DUE_TO_EXPIRE(2),

    /**
     * New Session Password Does Not Comply With Policy
     */
    NEW_SESSION_PASSWORD_DOES_NOT_COMPLY_WITH_POLICY(3),

    /**
     * Session Logout Complete
     */
    SESSION_LOGOUT_COMPLETE(4),

    /**
     * Invalid Username Or Password
     */
    INVALID_USERNAME_OR_PASSWORD(5),

    /**
     * Account Locked
     */
    ACCOUNT_LOCKED(6),

    /**
     * Logons Are Not Allowed At This Time
     */
    LOGONS_ARE_NOT_ALLOWED_AT_THIS_TIME(7),

    /**
     * Password Expired
     */
    PASSWORD_EXPIRED(8),

    /**
     * MsgSeqNum(34) received is too small
     */
    MSG_SEQ_NUM_RECEIVED_TOO_LOW(9),

    /**
     * NextExpectedMsgSeqNum(789) received is too large
     */
    NEXT_EXPECTED_MSG_SEQ_NUM_RECEIVED_TOO_HIGH(10),

    /**
     * Other
     */
    OTHER(101),

    /**
     * Invalid Message
     */
    INVALID_MESSAGE(102);

    private static final SessionStatus[] VALUES = values();

    private final int wire;

    SessionStatus(int wire) {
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
    public static SessionStatus get(int wire) {
        for (SessionStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
