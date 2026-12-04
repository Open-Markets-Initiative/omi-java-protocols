package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Code indicating the rejection motive
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionRejectReason {

    /**
     * Invalid Msg Type
     */
    INVALID_MSG_TYPE((short) 11),

    /**
     * Wrong Message Size
     */
    WRONG_MESSAGE_SIZE((short) 30),

    /**
     * Throttle Limit Exceeded
     */
    THROTTLE_LIMIT_EXCEEDED((short) 31),

    /**
     * Invalid Client Session Status
     */
    INVALID_CLIENT_SESSION_STATUS((short) 33),

    /**
     * Other
     */
    OTHER((short) 99);

    private static final SessionRejectReason[] BY_WIRE = new SessionRejectReason[256];

    static {
        for (SessionRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionRejectReason(short wire) {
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
    public static SessionRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
