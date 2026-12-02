package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Memx Tcp Heartbeat
     */
    HEARTBEAT((short) 0),

    /**
     * Memx Tcp Login Request
     */
    LOGIN_REQUEST((short) 100),

    /**
     * Memx Tcp Replay Request
     */
    REPLAY_REQUEST((short) 101),

    /**
     * Memx Tcp Replay All Request
     */
    REPLAY_ALL_REQUEST((short) 102),

    /**
     * Memx Tcp Stream Request
     */
    STREAM_REQUEST((short) 103),

    /**
     * Memx Tcp Unsequenced Message
     */
    UNSEQUENCED_MESSAGE((short) 104),

    /**
     * Memx Tcp Login Accepted Message
     */
    LOGIN_ACCEPTED((short) 1),

    /**
     * Memx Tcp Login Rejected Message
     */
    LOGIN_REJECTED((short) 2),

    /**
     * Memx Tcp Start of Session Message
     */
    START_OF_SESSION((short) 3),

    /**
     * Memx Tcp End of Session Message
     */
    END_OF_SESSION((short) 4),

    /**
     * Memx Tcp Replay Begin Message
     */
    REPLAY_BEGIN((short) 5),

    /**
     * Memx Tcp Replay Rejected Message
     */
    REPLAY_REJECTED((short) 6),

    /**
     * Memx Tcp Replay Complete Message
     */
    REPLAY_COMPLETE((short) 7),

    /**
     * Memx Tcp Stream Begin Message
     */
    STREAM_BEGIN((short) 8),

    /**
     * Memx Tcp Stream Rejected Message
     */
    STREAM_REJECTED((short) 9),

    /**
     * Memx Tcp Stream Complete Message
     */
    STREAM_COMPLETE((short) 10),

    /**
     * Memx Tcp Sequenced Message
     */
    SEQUENCED_MESSAGE((short) 11);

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
