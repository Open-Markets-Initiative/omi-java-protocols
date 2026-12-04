package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums;

/**
 * Status of the session.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionStatus {

    /**
     * Session Active
     */
    SESSION_ACTIVE((short) 0),

    /**
     * Invalid Username Or Ip Address
     */
    INVALID_USERNAME_OR_IP_ADDRESS((short) 5),

    /**
     * User Already Connected
     */
    USER_ALREADY_CONNECTED((short) 100);

    private static final SessionStatus[] BY_WIRE = new SessionStatus[256];

    static {
        for (SessionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionStatus(short wire) {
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
    public static SessionStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
