package omi.flyweights._24x._24xequities.memo.sbe.v1_13.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * 24X Tcp Heartbeat
     */
    HEARTBEAT((short) 0),

    /**
     * 24X Tcp Login Request
     */
    LOGIN_REQUEST((short) 100),

    /**
     * 24X Tcp Replay Request
     */
    REPLAY_REQUEST((short) 101),

    /**
     * 24X Tcp Replay All Request
     */
    REPLAY_ALL_REQUEST((short) 102),

    /**
     * 24X Tcp Stream Request
     */
    STREAM_REQUEST((short) 103),

    /**
     * 24X Tcp Unsequenced Message
     */
    UNSEQUENCED_MESSAGE((short) 104),

    /**
     * 24X Tcp Login Accepted Message
     */
    LOGIN_ACCEPTED((short) 1),

    /**
     * 24X Tcp Login Rejected Message
     */
    LOGIN_REJECTED((short) 2),

    /**
     * 24X Tcp Start of Session Message
     */
    START_OF_SESSION((short) 3),

    /**
     * 24X Tcp End of Session Message
     */
    END_OF_SESSION((short) 4),

    /**
     * 24X Tcp Replay Begin Message
     */
    REPLAY_BEGIN((short) 5),

    /**
     * 24X Tcp Replay Rejected Message
     */
    REPLAY_REJECTED((short) 6),

    /**
     * 24X Tcp Replay Complete Message
     */
    REPLAY_COMPLETE((short) 7),

    /**
     * 24X Tcp Stream Begin Message
     */
    STREAM_BEGIN((short) 8),

    /**
     * 24X Tcp Stream Rejected Message
     */
    STREAM_REJECTED((short) 9),

    /**
     * 24X Tcp Stream Complete Message
     */
    STREAM_COMPLETE((short) 10),

    /**
     * 24X Tcp Sequenced Message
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
