package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_63.enums;

/**
 * session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionOptional {

    /**
     * Session_0
     */
    SESSION_0((short) 0),

    /**
     * Session_1
     */
    SESSION_1((short) 1),

    /**
     * Session_2
     */
    SESSION_2((short) 2),

    /**
     * Session_3
     */
    SESSION_3((short) 3),

    /**
     * Session_4
     */
    SESSION_4((short) 4),

    /**
     * Session_5
     */
    SESSION_5((short) 5),

    /**
     * Session_6
     */
    SESSION_6((short) 6),

    /**
     * Session_7
     */
    SESSION_7((short) 7),

    /**
     * Session_8
     */
    SESSION_8((short) 8),

    /**
     * Session_9
     */
    SESSION_9((short) 9),

    /**
     * session
     */
    NO_VALUE((short) 255);

    private static final SessionOptional[] BY_WIRE = new SessionOptional[256];

    static {
        for (SessionOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionOptional(short wire) {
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
    public static SessionOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
