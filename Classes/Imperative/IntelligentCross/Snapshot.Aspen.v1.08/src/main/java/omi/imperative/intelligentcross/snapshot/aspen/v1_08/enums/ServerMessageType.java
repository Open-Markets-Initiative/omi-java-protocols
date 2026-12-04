package omi.imperative.intelligentcross.snapshot.aspen.v1_08.enums;

import java.util.Optional;

/**
 * Code identifying the TCPOut message sent by the server
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ServerMessageType {

    /**
     * Successful Login
     */
    SUCCESSFUL_LOGIN('A', "Successful Login"),

    /**
     * Login Reject
     */
    LOGIN_REJECT('J', "Login Reject"),

    /**
     * Heartbeat
     */
    HEARTBEAT('H', "Heartbeat"),

    /**
     * Binary Data
     */
    BINARY_DATA('S', "Binary Data");

    private final char wire;

    private final String description;

    ServerMessageType(char wire, String description) {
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
    public static Optional<ServerMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(SUCCESSFUL_LOGIN);
            case 'J' -> Optional.of(LOGIN_REJECT);
            case 'H' -> Optional.of(HEARTBEAT);
            case 'S' -> Optional.of(BINARY_DATA);
            default -> Optional.empty();
        };
    }
}
