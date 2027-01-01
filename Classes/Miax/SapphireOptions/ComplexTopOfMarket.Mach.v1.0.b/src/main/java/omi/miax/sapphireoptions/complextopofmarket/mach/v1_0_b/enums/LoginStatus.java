package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

import java.util.Optional;

/**
 * Login Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginStatus {

    /**
     * Login successful
     */
    LOGIN_SUCCESSFUL(' ', "Login successful"),

    /**
     * Rejected: Invalid Username/Computer ID combination
     */
    REJECTED('X', "Rejected: Invalid Username/Computer ID combination"),

    /**
     * Requested session is not available
     */
    REQUESTED_SESSION_IS_NOT_AVAILABLE('S', "Requested session is not available"),

    /**
     * Invalid start sequence number requested
     */
    INVALID_START_SEQUENCE_NUMBER_REQUESTED('N', "Invalid start sequence number requested"),

    /**
     * Incompatible Session protocol version
     */
    INCOMPATIBLE_SESSION_PROTOCOL_VERSION('I', "Incompatible Session protocol version"),

    /**
     * Incompatible Application protocol version
     */
    INCOMPATIBLE_APPLICATION_PROTOCOL_VERSION('A', "Incompatible Application protocol version"),

    /**
     * Request rejected because client already logged in
     */
    REQUEST_REJECTED_BECAUSE_CLIENT_ALREADY_LOGGED_IN('L', "Request rejected because client already logged in");

    private final char wire;

    private final String description;

    LoginStatus(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<LoginStatus> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(LOGIN_SUCCESSFUL);
            case 'X' -> Optional.of(REJECTED);
            case 'S' -> Optional.of(REQUESTED_SESSION_IS_NOT_AVAILABLE);
            case 'N' -> Optional.of(INVALID_START_SEQUENCE_NUMBER_REQUESTED);
            case 'I' -> Optional.of(INCOMPATIBLE_SESSION_PROTOCOL_VERSION);
            case 'A' -> Optional.of(INCOMPATIBLE_APPLICATION_PROTOCOL_VERSION);
            case 'L' -> Optional.of(REQUEST_REJECTED_BECAUSE_CLIENT_ALREADY_LOGGED_IN);
            default -> Optional.empty();
        };
    }
}
