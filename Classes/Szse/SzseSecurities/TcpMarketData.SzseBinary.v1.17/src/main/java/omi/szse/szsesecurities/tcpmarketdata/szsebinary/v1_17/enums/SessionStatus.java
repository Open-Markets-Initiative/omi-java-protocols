package omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Session status at a logout
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SessionStatus {

    /**
     * Active In Session
     */
    ACTIVE_IN_SESSION(0, "Active In Session"),

    /**
     * Session Password Has Been Changed
     */
    SESSION_PASSWORD_HAS_BEEN_CHANGED(1, "Session Password Has Been Changed"),

    /**
     * Session Password Shall Be Overdue
     */
    SESSION_PASSWORD_SHALL_BE_OVERDUE(2, "Session Password Shall Be Overdue"),

    /**
     * The New Session Password Is Not Consistent With The Instructions
     */
    THE_NEW_SESSION_PASSWORD_IS_NOT_CONSISTENT_WITH_THE_INSTRUCTIONS(3, "The New Session Password Is Not Consistent With The Instructions"),

    /**
     * Session Logout Is Complete
     */
    SESSION_LOGOUT_IS_COMPLETE(4, "Session Logout Is Complete"),

    /**
     * Illegal User Name Or Password
     */
    ILLEGAL_USER_NAME_OR_PASSWORD(5, "Illegal User Name Or Password"),

    /**
     * User Name Is Locked
     */
    USER_NAME_IS_LOCKED(6, "User Name Is Locked"),

    /**
     * Logon Is Prohibited At The Current Time
     */
    LOGON_IS_PROHIBITED_AT_THE_CURRENT_TIME(7, "Logon Is Prohibited At The Current Time"),

    /**
     * Password Is Overdue
     */
    PASSWORD_IS_OVERDUE(8, "Password Is Overdue"),

    /**
     * MsgSeqNum(34) received is too small
     */
    MSG_SEQ_NUM_RECEIVED_IS_TOO_SMALL(9, "MsgSeqNum(34) received is too small"),

    /**
     * NextExpectedMsgSeqNum(789) received is too large
     */
    NEXT_EXPECTED_MSG_SEQ_NUM_RECEIVED_IS_TOO_LARGE(10, "NextExpectedMsgSeqNum(789) received is too large"),

    /**
     * Others
     */
    OTHERS(101, "Others"),

    /**
     * Invalid Message
     */
    INVALID_MESSAGE(102, "Invalid Message");

    private final int wire;

    private final String description;

    SessionStatus(int wire, String description) {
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
    public static Optional<SessionStatus> fromWire(int wire) {
        return switch (wire) {
            case 0 -> Optional.of(ACTIVE_IN_SESSION);
            case 1 -> Optional.of(SESSION_PASSWORD_HAS_BEEN_CHANGED);
            case 2 -> Optional.of(SESSION_PASSWORD_SHALL_BE_OVERDUE);
            case 3 -> Optional.of(THE_NEW_SESSION_PASSWORD_IS_NOT_CONSISTENT_WITH_THE_INSTRUCTIONS);
            case 4 -> Optional.of(SESSION_LOGOUT_IS_COMPLETE);
            case 5 -> Optional.of(ILLEGAL_USER_NAME_OR_PASSWORD);
            case 6 -> Optional.of(USER_NAME_IS_LOCKED);
            case 7 -> Optional.of(LOGON_IS_PROHIBITED_AT_THE_CURRENT_TIME);
            case 8 -> Optional.of(PASSWORD_IS_OVERDUE);
            case 9 -> Optional.of(MSG_SEQ_NUM_RECEIVED_IS_TOO_SMALL);
            case 10 -> Optional.of(NEXT_EXPECTED_MSG_SEQ_NUM_RECEIVED_IS_TOO_LARGE);
            case 101 -> Optional.of(OTHERS);
            case 102 -> Optional.of(INVALID_MESSAGE);
            default -> Optional.empty();
        };
    }
}
