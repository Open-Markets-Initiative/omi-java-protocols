package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Code identifying this packet type
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum PacketType {

    /**
     * Rake Tcp Logon Request Message
     */
    LOGON_REQUEST_PACKET((byte) 53),

    /**
     * Rake Tcp Client Heartbeat Packet
     */
    MEMBER_HEARTBEAT_PACKET((byte) 55),

    /**
     * Rake Tcp Unsequenced Message
     */
    TCP_UNSEQUENCED_MESSAGE((byte) 54),

    /**
     * Rake Tcp Debug Packet
     */
    DEBUG_MESSAGE((byte) 48),

    /**
     * Rake Tcp End Of Session Message
     */
    END_OF_SESSION_MESSAGE((byte) 52),

    /**
     * Rake Tcp Logon Response Message
     */
    LOGON_RESPONSE_MESSAGE((byte) 49),

    /**
     * Rake Tcp Server Heartbeat Message
     */
    SERVER_HEARTBEAT_MESSAGE((byte) 51),

    /**
     * Rake Tcp Sequenced Message
     */
    TCP_SEQUENCED_MESSAGE((byte) 50);

    private static final PacketType[] BY_WIRE = new PacketType[256];

    static {
        for (PacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    PacketType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PacketType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
