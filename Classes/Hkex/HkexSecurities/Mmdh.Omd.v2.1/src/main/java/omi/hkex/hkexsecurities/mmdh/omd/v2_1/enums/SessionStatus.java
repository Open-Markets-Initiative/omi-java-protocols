package omi.hkex.hkexsecurities.mmdh.omd.v2_1.enums;

import java.util.Optional;

/**
 * Status of the session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionStatus {

    /**
     * Session Active
     */
    SESSION_ACTIVE((short) 0, "Session Active"),

    /**
     * Session Password Changed
     */
    SESSION_PASSWORD_CHANGED((short) 1, "Session Password Changed"),

    /**
     * Session Password Due To Expire
     */
    SESSION_PASSWORD_DUE_TO_EXPIRE((short) 2, "Session Password Due To Expire"),

    /**
     * New Session Password Does Not Comply With Policy
     */
    NEW_SESSION_PASSWORD_DOES_NOT_COMPLY_WITH_POLICY((short) 3, "New Session Password Does Not Comply With Policy"),

    /**
     * Invalid Username Or Password
     */
    INVALID_USERNAME_OR_PASSWORD((short) 5, "Invalid Username Or Password"),

    /**
     * Account Locked
     */
    ACCOUNT_LOCKED((short) 6, "Account Locked"),

    /**
     * Password Expired
     */
    PASSWORD_EXPIRED((short) 8, "Password Expired"),

    /**
     * Session Active Refresh Required
     */
    SESSION_ACTIVE_REFRESH_REQUIRED((short) 101, "Session Active Refresh Required"),

    /**
     * Logon From Second Connection
     */
    LOGON_FROM_SECOND_CONNECTION((short) 102, "Logon From Second Connection"),

    /**
     * Heartbeat Timeout
     */
    HEARTBEAT_TIMEOUT((short) 103, "Heartbeat Timeout"),

    /**
     * Already Connected
     */
    ALREADY_CONNECTED((short) 104, "Already Connected"),

    /**
     * Client Public Key Generation Issue
     */
    CLIENT_PUBLIC_KEY_GENERATION_ISSUE((short) 105, "Client Public Key Generation Issue");

    private final short wire;

    private final String description;

    SessionStatus(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<SessionStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(SESSION_ACTIVE);
            case 1 -> Optional.of(SESSION_PASSWORD_CHANGED);
            case 2 -> Optional.of(SESSION_PASSWORD_DUE_TO_EXPIRE);
            case 3 -> Optional.of(NEW_SESSION_PASSWORD_DOES_NOT_COMPLY_WITH_POLICY);
            case 5 -> Optional.of(INVALID_USERNAME_OR_PASSWORD);
            case 6 -> Optional.of(ACCOUNT_LOCKED);
            case 8 -> Optional.of(PASSWORD_EXPIRED);
            case 101 -> Optional.of(SESSION_ACTIVE_REFRESH_REQUIRED);
            case 102 -> Optional.of(LOGON_FROM_SECOND_CONNECTION);
            case 103 -> Optional.of(HEARTBEAT_TIMEOUT);
            case 104 -> Optional.of(ALREADY_CONNECTED);
            case 105 -> Optional.of(CLIENT_PUBLIC_KEY_GENERATION_ISSUE);
            default -> Optional.empty();
        };
    }
}
