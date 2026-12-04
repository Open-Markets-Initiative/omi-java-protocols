package omi.flyweights.cixats.cixaspen.snapshot.tcpout.v1_1.enums;

/**
 * Code identifying the TcpOut packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PacketType {

    /**
     * TcpOut Login Message
     */
    LOGIN_MESSAGE('L'),

    /**
     * TcpOut Client Heartbeat Message
     */
    CLIENT_HEARTBEAT_MESSAGE('R'),

    /**
     * TcpOut Successful Login Message
     */
    SUCCESSFUL_LOGIN_MESSAGE('A'),

    /**
     * TcpOut Login Reject Message
     */
    LOGIN_REJECT_MESSAGE('J'),

    /**
     * TcpOut Server Heartbeat Message
     */
    SERVER_HEARTBEAT_MESSAGE('H'),

    /**
     * TcpOut Binary Data Message
     */
    BINARY_DATA_MESSAGE('S');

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
