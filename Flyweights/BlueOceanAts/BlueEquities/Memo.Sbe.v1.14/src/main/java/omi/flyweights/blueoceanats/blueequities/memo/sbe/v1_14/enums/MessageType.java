package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * BlueOceanAts Tcp Heartbeat
     */
    HEARTBEAT((short) 0),

    /**
     * BlueOceanAts Tcp Login Request
     */
    LOGIN_REQUEST((short) 100),

    /**
     * BlueOceanAts Tcp Replay Request
     */
    REPLAY_REQUEST((short) 101),

    /**
     * BlueOceanAts Tcp Replay All Request
     */
    REPLAY_ALL_REQUEST((short) 102),

    /**
     * BlueOceanAts Tcp Stream Request
     */
    STREAM_REQUEST((short) 103),

    /**
     * BlueOceanAts Tcp Unsequenced Message
     */
    UNSEQUENCED_MESSAGE((short) 104),

    /**
     * BlueOceanAts Tcp Login Accepted Message
     */
    LOGIN_ACCEPTED((short) 1),

    /**
     * BlueOceanAts Tcp Login Rejected Message
     */
    LOGIN_REJECTED((short) 2),

    /**
     * BlueOceanAts Tcp Start of Session Message
     */
    START_OF_SESSION((short) 3),

    /**
     * BlueOceanAts Tcp End of Session Message
     */
    END_OF_SESSION((short) 4),

    /**
     * BlueOceanAts Tcp Replay Begin Message
     */
    REPLAY_BEGIN((short) 5),

    /**
     * BlueOceanAts Tcp Replay Rejected Message
     */
    REPLAY_REJECTED((short) 6),

    /**
     * BlueOceanAts Tcp Replay Complete Message
     */
    REPLAY_COMPLETE((short) 7),

    /**
     * BlueOceanAts Tcp Stream Begin Message
     */
    STREAM_BEGIN((short) 8),

    /**
     * BlueOceanAts Tcp Stream Rejected Message
     */
    STREAM_REJECTED((short) 9),

    /**
     * BlueOceanAts Tcp Stream Complete Message
     */
    STREAM_COMPLETE((short) 10),

    /**
     * BlueOceanAts Tcp Sequenced Message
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
