package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

/**
 * Indicates the scope of self-match prevention
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SmpLevel {

    /**
     * Empty
     */
    EMPTY((short) 0),

    /**
     * Within A Member
     */
    WITHIN_A_MEMBER((short) 1),

    /**
     * Across Members
     */
    ACROSS_MEMBERS((short) 2);

    private static final SmpLevel[] BY_WIRE = new SmpLevel[256];

    static {
        for (SmpLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SmpLevel(short wire) {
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
    public static SmpLevel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
