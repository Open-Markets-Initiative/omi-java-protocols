package omi.flyweights.otcmarkets.linkats.referencedatanocusip.link.v4_10_4.enums;

/**
 * Security action indicator.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityAction {

    /**
     * Update existing security
     */
    UPDATE((short) 1),

    /**
     * Add new security
     */
    ADD((short) 2),

    /**
     * Delete security
     */
    DELETE((short) 3),

    /**
     * Spin refresh
     */
    SPIN((short) 4);

    private static final SecurityAction[] BY_WIRE = new SecurityAction[256];

    static {
        for (SecurityAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityAction(short wire) {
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
    public static SecurityAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
