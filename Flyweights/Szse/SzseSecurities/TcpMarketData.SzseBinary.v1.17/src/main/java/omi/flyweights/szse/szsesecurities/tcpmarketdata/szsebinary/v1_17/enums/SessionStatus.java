package omi.flyweights.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.enums;

/**
 * Session status at a logout
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SessionStatus {

    /**
     * Active In Session
     */
    ACTIVE_IN_SESSION(0),

    /**
     * Session Password Has Been Changed
     */
    SESSION_PASSWORD_HAS_BEEN_CHANGED(1),

    /**
     * Session Password Shall Be Overdue
     */
    SESSION_PASSWORD_SHALL_BE_OVERDUE(2),

    /**
     * The New Session Password Is Not Consistent With The Instructions
     */
    THE_NEW_SESSION_PASSWORD_IS_NOT_CONSISTENT_WITH_THE_INSTRUCTIONS(3),

    /**
     * Session Logout Is Complete
     */
    SESSION_LOGOUT_IS_COMPLETE(4),

    /**
     * Illegal User Name Or Password
     */
    ILLEGAL_USER_NAME_OR_PASSWORD(5),

    /**
     * User Name Is Locked
     */
    USER_NAME_IS_LOCKED(6),

    /**
     * Logon Is Prohibited At The Current Time
     */
    LOGON_IS_PROHIBITED_AT_THE_CURRENT_TIME(7),

    /**
     * Password Is Overdue
     */
    PASSWORD_IS_OVERDUE(8),

    /**
     * MsgSeqNum(34) received is too small
     */
    MSG_SEQ_NUM_RECEIVED_IS_TOO_SMALL(9),

    /**
     * NextExpectedMsgSeqNum(789) received is too large
     */
    NEXT_EXPECTED_MSG_SEQ_NUM_RECEIVED_IS_TOO_LARGE(10),

    /**
     * Others
     */
    OTHERS(101),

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
