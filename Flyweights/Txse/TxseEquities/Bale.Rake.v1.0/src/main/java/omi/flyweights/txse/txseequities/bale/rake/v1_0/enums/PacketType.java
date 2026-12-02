package omi.flyweights.txse.txseequities.bale.rake.v1_0.enums;

/**
 * Enum RakeUdpPacketType. Identifies the Rake Udp packet variant. Informational only.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum PacketType {

    /**
     * Sequenced data packet.
     */
    SEQUENCED_DATA((byte) 0),

    /**
     * Heartbeat only. Sequence is set to the next expected sequence and the message count is 0.
     */
    HEARTBEAT((byte) 1),

    /**
     * First packet of the session. Both the sequence and message count are 0. May repeat multiple times.
     */
    START_OF_SESSION((byte) 2),

    /**
     * Last packet of the session. Sequence is the highest known for the session; count is 0. Repeats at some small interval. No payload data is sent after the first EOS packet.
     */
    END_OF_SESSION((byte) 3),

    /**
     * Reserved for future use.
     */
    GAP_FILL_REQUEST((byte) 4),

    /**
     * Reserved for future use.
     */
    GAP_FILL_RESPONSE((byte) 5);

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
