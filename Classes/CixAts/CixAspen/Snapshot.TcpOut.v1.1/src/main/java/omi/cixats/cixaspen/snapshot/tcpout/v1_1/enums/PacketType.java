package omi.cixats.cixaspen.snapshot.tcpout.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the TcpOut packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PacketType {

    /**
     * TcpOut Login Message
     */
    LOGIN_MESSAGE('L', "TcpOut Login Message"),

    /**
     * TcpOut Client Heartbeat Message
     */
    CLIENT_HEARTBEAT_MESSAGE('R', "TcpOut Client Heartbeat Message"),

    /**
     * TcpOut Successful Login Message
     */
    SUCCESSFUL_LOGIN_MESSAGE('A', "TcpOut Successful Login Message"),

    /**
     * TcpOut Login Reject Message
     */
    LOGIN_REJECT_MESSAGE('J', "TcpOut Login Reject Message"),

    /**
     * TcpOut Server Heartbeat Message
     */
    SERVER_HEARTBEAT_MESSAGE('H', "TcpOut Server Heartbeat Message"),

    /**
     * TcpOut Binary Data Message
     */
    BINARY_DATA_MESSAGE('S', "TcpOut Binary Data Message");

    private final char wire;

    private final String description;

    PacketType(char wire, String description) {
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
    public static Optional<PacketType> fromWire(char wire) {
        return switch (wire) {
            case 'L' -> Optional.of(LOGIN_MESSAGE);
            case 'R' -> Optional.of(CLIENT_HEARTBEAT_MESSAGE);
            case 'A' -> Optional.of(SUCCESSFUL_LOGIN_MESSAGE);
            case 'J' -> Optional.of(LOGIN_REJECT_MESSAGE);
            case 'H' -> Optional.of(SERVER_HEARTBEAT_MESSAGE);
            case 'S' -> Optional.of(BINARY_DATA_MESSAGE);
            default -> Optional.empty();
        };
    }
}
