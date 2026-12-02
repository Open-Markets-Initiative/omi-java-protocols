package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.enums;

/**
 * Code identifying this packet type sent by the client
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClientPacketType {

    /**
     * SoupbinTcp Debug Packet
     */
    DEBUG_PACKET('+'),

    /**
     * SoupbinTcp Login Request Packet
     */
    LOGIN_REQUEST_PACKET('L'),

    /**
     * Soupbin Tcp Unsequenced Data Packet
     */
    UNSEQUENCED_DATA_PACKET('U'),

    /**
     * SoupbinTcp Client Heartbeat Packet
     */
    CLIENT_HEARTBEAT_PACKET('R'),

    /**
     * SoupbinTcp Logout Request Packet
     */
    LOGOUT_REQUEST_PACKET('O');

    private static final ClientPacketType[] BY_WIRE = new ClientPacketType[256];

    static {
        for (ClientPacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClientPacketType(char wire) {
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
    public static ClientPacketType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
