package omi.imperative.intelligentcross.snapshot.aspen.v1_08.enums;

import java.util.Optional;

/**
 * Code identifying the TCPOut message sent by the client
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClientMessageType {

    /**
     * Login
     */
    LOGIN('L', "Login"),

    /**
     * Heartbeat
     */
    HEARTBEAT('R', "Heartbeat");

    private final char wire;

    private final String description;

    ClientMessageType(char wire, String description) {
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
    public static Optional<ClientMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LOGIN);
            case 'R' -> Optional.of(HEARTBEAT);
            default -> Optional.empty();
        };
    }
}
