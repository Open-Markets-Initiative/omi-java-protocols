package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.enums;

/**
 * Price change compared to the most recent price
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceDirection {

    /**
     * Up
     */
    UP((short) 1),

    /**
     * Down
     */
    DOWN((short) 2),

    /**
     * Same
     */
    SAME((short) 3),

    /**
     * Other
     */
    OTHER((short) 0);

    private static final PriceDirection[] BY_WIRE = new PriceDirection[256];

    static {
        for (PriceDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceDirection(short wire) {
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
    public static PriceDirection get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
