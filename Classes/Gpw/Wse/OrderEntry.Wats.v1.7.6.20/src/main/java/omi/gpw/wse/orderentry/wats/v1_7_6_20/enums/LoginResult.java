package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Login response status code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LoginResult {

    /**
     * Successful login
     */
    OK((short) 1, "Successful login"),

    /**
     * User not found
     */
    NOT_FOUND((short) 2, "User not found"),

    /**
     * Authorization failure
     */
    INVALID_TOKEN((short) 3, "Authorization failure"),

    /**
     * Already logged in
     */
    ALREADY_LOGGED_IN((short) 4, "Already logged in"),

    /**
     * Account locked
     */
    ACCOUNT_LOCKED((short) 5, "Account locked"),

    /**
     * Login is currently unavailable due to reasons such as service unavailability
     */
    LOGIN_NOT_ALLOWED((short) 6, "Login is currently unavailable due to reasons such as service unavailability"),

    /**
     * The login parameters, such as the connection ID, are invalid
     */
    INVALID_LOGIN_PARAMETERS((short) 7, "The login parameters, such as the connection ID, are invalid"),

    /**
     * The login attempt failed due to exceeding the anti-flooding threshold
     */
    THROTTLING_TEMPORARY_LOCK((short) 8, "The login attempt failed due to exceeding the anti-flooding threshold"),

    /**
     * Other errors
     */
    OTHER((short) 9, "Other errors");

    private final short wire;

    private final String description;

    LoginResult(short wire, String description) {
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
    public static Optional<LoginResult> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(OK);
            case 2 -> Optional.of(NOT_FOUND);
            case 3 -> Optional.of(INVALID_TOKEN);
            case 4 -> Optional.of(ALREADY_LOGGED_IN);
            case 5 -> Optional.of(ACCOUNT_LOCKED);
            case 6 -> Optional.of(LOGIN_NOT_ALLOWED);
            case 7 -> Optional.of(INVALID_LOGIN_PARAMETERS);
            case 8 -> Optional.of(THROTTLING_TEMPORARY_LOCK);
            case 9 -> Optional.of(OTHER);
            default -> Optional.empty();
        };
    }
}
