package omi.flyweights.siac.opra.output.obi.v4_0.enums;

/**
 * 0x00 for regular trading session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionIndicator {

    /**
     * Regular Trading Session
     */
    REGULAR((short) 0),

    /**
     * ASCII 'X' for Pre-Market extended hours trading session (only used during Pre-Market Extended Session)
     */
    PRE_MARKET((short) 88);

    private static final SessionIndicator[] BY_WIRE = new SessionIndicator[256];

    static {
        for (SessionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionIndicator(short wire) {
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
    public static SessionIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
