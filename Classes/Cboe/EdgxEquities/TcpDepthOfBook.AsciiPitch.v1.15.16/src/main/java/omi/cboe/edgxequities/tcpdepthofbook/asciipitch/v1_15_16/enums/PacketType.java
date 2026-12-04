package omi.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums;

import java.util.Optional;

/**
 * Code identifying this packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PacketType {

    /**
     * Soup 2.0 Debug Packet
     */
    DEBUG_PACKET('+', "Soup 2.0 Debug Packet"),

    /**
     * Soup 2.0 Login Accepted Packet
     */
    LOGIN_ACCEPTED_PACKET('A', "Soup 2.0 Login Accepted Packet"),

    /**
     * Soup 2.0 Login Rejected Packet
     */
    LOGIN_REJECTED_PACKET('J', "Soup 2.0 Login Rejected Packet"),

    /**
     * Sequenced Data Packet
     */
    SEQUENCED_DATA_PACKET('S', "Sequenced Data Packet"),

    /**
     * Soup 2.0 Server Heartbeat Packet
     */
    SERVER_HEARTBEAT_PACKET('H', "Soup 2.0 Server Heartbeat Packet"),

    /**
     * Soup 2.0 Login Request Packet
     */
    LOGIN_REQUEST_PACKET('L', "Soup 2.0 Login Request Packet"),

    /**
     * Soup 2.0 Unsequenced Data Packet
     */
    UNSEQUENCED_DATA_PACKET('U', "Soup 2.0 Unsequenced Data Packet"),

    /**
     * Soup 2.0 Client Heartbeat Packet
     */
    CLIENT_HEARTBEAT_PACKET('R', "Soup 2.0 Client Heartbeat Packet"),

    /**
     * Soup 2.0 Logout Request Packet
     */
    LOGOUT_REQUEST_PACKET('O', "Soup 2.0 Logout Request Packet");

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
            case '+' -> Optional.of(DEBUG_PACKET);
            case 'A' -> Optional.of(LOGIN_ACCEPTED_PACKET);
            case 'J' -> Optional.of(LOGIN_REJECTED_PACKET);
            case 'S' -> Optional.of(SEQUENCED_DATA_PACKET);
            case 'H' -> Optional.of(SERVER_HEARTBEAT_PACKET);
            case 'L' -> Optional.of(LOGIN_REQUEST_PACKET);
            case 'U' -> Optional.of(UNSEQUENCED_DATA_PACKET);
            case 'R' -> Optional.of(CLIENT_HEARTBEAT_PACKET);
            case 'O' -> Optional.of(LOGOUT_REQUEST_PACKET);
            default -> Optional.empty();
        };
    }
}
