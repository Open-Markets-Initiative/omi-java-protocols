package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums;

/**
 * Code identifying this packet type sent by the server
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ServerPacketType {

    /**
     * SoupbinTcp Debug Packet
     */
    DEBUG_PACKET('+'),

    /**
     * SoupbinTcp Login Accepted Packet
     */
    LOGIN_ACCEPTED_PACKET('A'),

    /**
     * SoupbinTcp Login Rejected Packet
     */
    LOGIN_REJECTED_PACKET('J'),

    /**
     * Sequenced Data Packet
     */
    SEQUENCED_DATA_PACKET('S'),

    /**
     * SoupbinTcp Unsequenced Data Packet sent by the server
     */
    UNSEQUENCED_DATA_PACKET('U'),

    /**
     * SoupbinTcp Server Heartbeat Packet
     */
    SERVER_HEARTBEAT_PACKET('H'),

    /**
     * SoupbinTcp Login End of Session Packet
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
