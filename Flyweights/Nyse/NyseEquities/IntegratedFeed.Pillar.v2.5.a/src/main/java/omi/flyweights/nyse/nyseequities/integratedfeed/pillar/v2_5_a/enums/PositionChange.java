package omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums;

/**
 * Currently defaulted to 0.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PositionChange {

    /**
     * Kept position in book
     */
    KEPT((short) 0),

    /**
     * Lost position in book
     */
    LOST((short) 1);

    private static final PositionChange[] BY_WIRE = new PositionChange[256];

    static {
        for (PositionChange value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PositionChange(short wire) {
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
    public static PositionChange get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
