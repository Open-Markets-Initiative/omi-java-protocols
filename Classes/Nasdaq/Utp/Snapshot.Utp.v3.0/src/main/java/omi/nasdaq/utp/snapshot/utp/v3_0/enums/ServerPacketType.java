package omi.nasdaq.utp.snapshot.utp.v3_0.enums;

import java.util.Optional;

/**
 * Code identifying the SoupBinTCP packet type sent by the server
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ServerPacketType {

    /**
     * Sequenced Data Packet
     */
    SEQUENCED_DATA_PACKET('S', "Sequenced Data Packet"),

    /**
     * SoupBinTCP Debug Packet
     */
    DEBUG_PACKET('+', "SoupBinTCP Debug Packet"),

    /**
     * SoupBinTCP Login Accepted Packet
     */
    LOGIN_ACCEPTED_PACKET('A', "SoupBinTCP Login Accepted Packet"),

    /**
     * SoupBinTCP Login Rejected Packet
     */
    LOGIN_REJECTED_PACKET('J', "SoupBinTCP Login Rejected Packet"),

    /**
     * SoupBinTCP Server Heartbeat Packet
     */
    SERVER_HEARTBEAT_PACKET('H', "SoupBinTCP Server Heartbeat Packet"),

    /**
     * SoupBinTCP End of Session Packet
     */
    END_OF_SESSION_PACKET('Z', "SoupBinTCP End of Session Packet");

    private final char wire;

    private final String description;

    ServerPacketType(char wire, String description) {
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
    public static Optional<ServerPacketType> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(SEQUENCED_DATA_PACKET);
            case '+' -> Optional.of(DEBUG_PACKET);
            case 'A' -> Optional.of(LOGIN_ACCEPTED_PACKET);
            case 'J' -> Optional.of(LOGIN_REJECTED_PACKET);
            case 'H' -> Optional.of(SERVER_HEARTBEAT_PACKET);
            case 'Z' -> Optional.of(END_OF_SESSION_PACKET);
            default -> Optional.empty();
        };
    }
}
