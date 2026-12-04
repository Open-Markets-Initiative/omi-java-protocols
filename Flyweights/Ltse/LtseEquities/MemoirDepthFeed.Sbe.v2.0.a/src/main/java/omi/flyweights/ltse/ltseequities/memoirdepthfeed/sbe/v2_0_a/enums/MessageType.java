package omi.flyweights.ltse.ltseequities.memoirdepthfeed.sbe.v2_0_a.enums;

/**
 * Memx Udp Message Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Memx Udp Heartbeat Message
     */
    HEARTBEAT_MESSAGE((short) 0),

    /**
     * Memx Udp Session Shutdown Message
     */
    SESSION_SHUTDOWN_MESSAGE((short) 1),

    /**
     * Memx Udp Sequenced Message
     */
    SEQUENCED_MESSAGE((short) 2);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
