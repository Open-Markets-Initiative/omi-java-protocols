package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_4.enums;

/**
 * Session indicator used to distinguish between the T and T+1 sessions
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Session {

    /**
     * Statistics for T Session
     */
    STATISTICS_FOR_T_SESSION((short) 0),

    /**
     * Statistics for T+1 Session
     */
    STATISTICS_FOR_T_PLUS_ONE_SESSION((short) 1);

    private static final Session[] BY_WIRE = new Session[256];

    static {
        for (Session value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Session(short wire) {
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
    public static Session get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
