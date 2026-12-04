package omi.flyweights.nasdaq.utp.snapshot.utp.v3_0.enums;

/**
 * Code identifying the SoupBinTCP packet type sent by the server
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ServerPacketType {

    /**
     * Sequenced Data Packet
     */
    SEQUENCED_DATA_PACKET('S'),

    /**
     * SoupBinTCP Debug Packet
     */
    DEBUG_PACKET('+'),

    /**
     * SoupBinTCP Login Accepted Packet
     */
    LOGIN_ACCEPTED_PACKET('A'),

    /**
     * SoupBinTCP Login Rejected Packet
     */
    LOGIN_REJECTED_PACKET('J'),

    /**
     * SoupBinTCP Server Heartbeat Packet
     */
    SERVER_HEARTBEAT_PACKET('H'),

    /**
     * SoupBinTCP End of Session Packet
     */
    END_OF_SESSION_PACKET('Z');

    private static final ServerPacketType[] BY_WIRE = new ServerPacketType[256];

    static {
        for (ServerPacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ServerPacketType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ServerPacketType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
