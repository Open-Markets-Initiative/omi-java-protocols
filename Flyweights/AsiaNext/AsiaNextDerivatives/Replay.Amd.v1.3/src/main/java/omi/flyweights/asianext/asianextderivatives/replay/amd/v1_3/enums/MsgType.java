package omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.enums;

/**
 * Message type identifier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * If a recipient wishes to use the message replay service, they must first be authenticated by sending a Login message to the relevant replay server.
     */
    LOGIN_MESSAGE((short) 13),

    /**
     * The recipient sends a Replay Request message to request a particular message or range of messages from the replay server.
     */
    REPLAY_REQUEST_MESSAGE((short) 14),

    /**
     * AsiaNext will send a Replay Response message to the recipient to acknowledge a successful Login or to report problems with a Resend Request.
     */
    REPLAY_RESPONSE_MESSAGE((short) 15);

    private static final MsgType[] BY_WIRE = new MsgType[256];

    static {
        for (MsgType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MsgType(short wire) {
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
    public static MsgType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
