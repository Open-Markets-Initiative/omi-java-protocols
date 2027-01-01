package omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

import java.util.Optional;

/**
 * Login message type, the character every Login message opens with
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoginMessageType {

    /**
     * Login request. The Bitnomial trading system requires a Connection to be provisioned in order to login; ConnectionIDs are provided as a hex-encoded byte string that must be converted into a single uint64, and AuthTokens as hex-encoded byte strings
     */
    LOGIN_REQUEST('L', "Login request. The Bitnomial trading system requires a Connection to be provisioned in order to login; ConnectionIDs are provided as a hex-encoded byte string that must be converted into a single uint64, and AuthTokens as hex-encoded byte strings"),

    /**
     * Logout request
     */
    LOGOUT_REQUEST('K', "Logout request"),

    /**
     * Login/out reply: the login or logout is acknowledged
     */
    LOGIN_LOGOUT_ACK('A', "Login/out reply: the login or logout is acknowledged"),

    /**
     * Login/out reply: the login or logout is rejected
     */
    LOGIN_LOGOUT_REJECT('R', "Login/out reply: the login or logout is rejected");

    private final char wire;

    private final String description;

    LoginMessageType(char wire, String description) {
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
    public static Optional<LoginMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LOGIN_REQUEST);
            case 'K' -> Optional.of(LOGOUT_REQUEST);
            case 'A' -> Optional.of(LOGIN_LOGOUT_ACK);
            case 'R' -> Optional.of(LOGIN_LOGOUT_REJECT);
            default -> Optional.empty();
        };
    }
}
