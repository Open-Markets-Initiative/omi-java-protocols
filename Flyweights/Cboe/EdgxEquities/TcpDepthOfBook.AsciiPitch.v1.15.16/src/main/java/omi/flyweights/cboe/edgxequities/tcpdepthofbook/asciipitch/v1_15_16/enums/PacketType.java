package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums;

/**
 * Code identifying this packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PacketType {

    /**
     * Soup 2.0 Debug Packet
     */
    DEBUG_PACKET('+'),

    /**
     * Soup 2.0 Login Accepted Packet
     */
    LOGIN_ACCEPTED_PACKET('A'),

    /**
     * Soup 2.0 Login Rejected Packet
     */
    LOGIN_REJECTED_PACKET('J'),

    /**
     * Sequenced Data Packet
     */
    SEQUENCED_DATA_PACKET('S'),

    /**
     * Soup 2.0 Server Heartbeat Packet
     */
    SERVER_HEARTBEAT_PACKET('H'),

    /**
     * Soup 2.0 Login Request Packet
     */
    LOGIN_REQUEST_PACKET('L'),

    /**
     * Soup 2.0 Unsequenced Data Packet
     */
    UNSEQUENCED_DATA_PACKET('U'),

    /**
     * Soup 2.0 Client Heartbeat Packet
     */
    CLIENT_HEARTBEAT_PACKET('R'),

    /**
     * Soup 2.0 Logout Request Packet
     */
    LOGOUT_REQUEST_PACKET('O');

    private static final PacketType[] BY_WIRE = new PacketType[256];

    static {
        for (PacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PacketType(char wire) {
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
    public static PacketType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
