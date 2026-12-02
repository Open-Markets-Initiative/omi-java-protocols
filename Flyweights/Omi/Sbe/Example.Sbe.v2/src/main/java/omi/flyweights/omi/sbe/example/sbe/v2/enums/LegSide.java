package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * legSide
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LegSide {

    /**
     * BUY
     */
    BUY((short) 1),

    /**
     * SELL
     */
    SELL((short) 2),

    /**
     * UNSET
     */
    UNSET((short) 0);

    private static final LegSide[] BY_WIRE = new LegSide[256];

    static {
        for (LegSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LegSide(short wire) {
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
    public static LegSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
