package omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Ltse Tcp Heartbeat
     */
    HEARTBEAT((short) 0),

    /**
     * Ltse Tcp Login Request
     */
    LOGIN_REQUEST((short) 100),

    /**
     * Ltse Tcp Replay Request
     */
    REPLAY_REQUEST((short) 101),

    /**
     * Ltse Tcp Replay All Request
     */
    REPLAY_ALL_REQUEST((short) 102),

    /**
     * Ltse Tcp Stream Request
     */
    STREAM_REQUEST((short) 103),

    /**
     * Ltse Tcp Unsequenced Message
     */
    UNSEQUENCED_MESSAGE((short) 104),

    /**
     * Ltse Tcp Login Accepted Message
     */
    LOGIN_ACCEPTED((short) 1),

    /**
     * Ltse Tcp Login Rejected Message
     */
    LOGIN_REJECTED((short) 2),

    /**
     * Ltse Tcp Start of Session Message
     */
    START_OF_SESSION((short) 3),

    /**
     * Ltse Tcp End of Session Message
     */
    END_OF_SESSION((short) 4),

    /**
     * Ltse Tcp Replay Begin Message
     */
    REPLAY_BEGIN((short) 5),

    /**
     * Ltse Tcp Replay Rejected Message
     */
    REPLAY_REJECTED((short) 6),

    /**
     * Ltse Tcp Replay Complete Message
     */
    REPLAY_COMPLETE((short) 7),

    /**
     * Ltse Tcp Stream Begin Message
     */
    STREAM_BEGIN((short) 8),

    /**
     * Ltse Tcp Stream Rejected Message
     */
    STREAM_REJECTED((short) 9),

    /**
     * Ltse Tcp Stream Complete Message
     */
    STREAM_COMPLETE((short) 10),

    /**
     * Ltse Tcp Sequenced Message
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
