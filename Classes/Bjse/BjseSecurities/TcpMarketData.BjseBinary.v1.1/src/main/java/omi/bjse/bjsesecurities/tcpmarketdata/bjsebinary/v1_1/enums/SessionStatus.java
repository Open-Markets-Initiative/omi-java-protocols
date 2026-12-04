package omi.bjse.bjsesecurities.tcpmarketdata.bjsebinary.v1_1.enums;

import java.util.Optional;

/**
 * Session status at logout
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SessionStatus {

    /**
     * Session Active
     */
    SESSION_ACTIVE(0, "Session Active"),

    /**
     * Session Password Changed
     */
    SESSION_PASSWORD_CHANGED(1, "Session Password Changed"),

    /**
     * Session Password Due To Expire
     */
    SESSION_PASSWORD_DUE_TO_EXPIRE(2, "Session Password Due To Expire"),

    /**
     * New Session Password Does Not Comply With Policy
     */
    NEW_SESSION_PASSWORD_DOES_NOT_COMPLY_WITH_POLICY(3, "New Session Password Does Not Comply With Policy"),

    /**
     * Session Logout Complete
     */
    SESSION_LOGOUT_COMPLETE(4, "Session Logout Complete"),

    /**
     * Invalid Username Or Password
     */
    INVALID_USERNAME_OR_PASSWORD(5, "Invalid Username Or Password"),

    /**
     * Account Locked
     */
    ACCOUNT_LOCKED(6, "Account Locked"),

    /**
     * Logons Are Not Allowed At This Time
     */
    LOGONS_ARE_NOT_ALLOWED_AT_THIS_TIME(7, "Logons Are Not Allowed At This Time"),

    /**
     * Password Expired
     */
    PASSWORD_EXPIRED(8, "Password Expired"),

    /**
     * MsgSeqNum(34) received is too small
     */
    MSG_SEQ_NUM_RECEIVED_TOO_LOW(9, "MsgSeqNum(34) received is too small"),

    /**
     * NextExpectedMsgSeqNum(789) received is too large
     */
    NEXT_EXPECTED_MSG_SEQ_NUM_RECEIVED_TOO_HIGH(10, "NextExpectedMsgSeqNum(789) received is too large"),

    /**
     * Other
     */
    OTHER(101, "Other"),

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
            case 0 -> Optional.of(SESSION_ACTIVE);
            case 1 -> Optional.of(SESSION_PASSWORD_CHANGED);
            case 2 -> Optional.of(SESSION_PASSWORD_DUE_TO_EXPIRE);
            case 3 -> Optional.of(NEW_SESSION_PASSWORD_DOES_NOT_COMPLY_WITH_POLICY);
            case 4 -> Optional.of(SESSION_LOGOUT_COMPLETE);
            case 5 -> Optional.of(INVALID_USERNAME_OR_PASSWORD);
            case 6 -> Optional.of(ACCOUNT_LOCKED);
            case 7 -> Optional.of(LOGONS_ARE_NOT_ALLOWED_AT_THIS_TIME);
            case 8 -> Optional.of(PASSWORD_EXPIRED);
            case 9 -> Optional.of(MSG_SEQ_NUM_RECEIVED_TOO_LOW);
            case 10 -> Optional.of(NEXT_EXPECTED_MSG_SEQ_NUM_RECEIVED_TOO_HIGH);
            case 101 -> Optional.of(OTHER);
            case 102 -> Optional.of(INVALID_MESSAGE);
            default -> Optional.empty();
        };
    }
}
