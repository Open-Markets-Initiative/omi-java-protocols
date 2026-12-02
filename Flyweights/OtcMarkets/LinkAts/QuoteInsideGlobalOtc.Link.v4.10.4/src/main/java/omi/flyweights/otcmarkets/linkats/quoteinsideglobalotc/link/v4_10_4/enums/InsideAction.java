package omi.flyweights.otcmarkets.linkats.quoteinsideglobalotc.link.v4_10_4.enums;

/**
 * Inside action indicator (Add, Delete, Spin).
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InsideAction {

    /**
     * Add inside quote
     */
    ADD((short) 2),

    /**
     * Delete inside quote
     */
    DELETE((short) 3),

    /**
     * Spin refresh
     */
    SPIN((short) 4);

    private static final InsideAction[] BY_WIRE = new InsideAction[256];

    static {
        for (InsideAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InsideAction(short wire) {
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
    public static InsideAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
