package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums;

/**
 * Code identifying the SoupBinTCP packet type sent by the client
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClientPacketType {

    /**
     * Unsequenced Data Packet
     */
    UNSEQUENCED_DATA_PACKET('U'),

    /**
     * SoupBinTCP Debug Packet
     */
    DEBUG_PACKET('+'),

    /**
     * SoupBinTCP Login Request Packet
     */
    LOGIN_REQUEST_PACKET('L'),

    /**
     * SoupBinTCP Client Heartbeat Packet
     */
    CLIENT_HEARTBEAT_PACKET('R'),

    /**
     * SoupBinTCP Logout Request Packet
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
