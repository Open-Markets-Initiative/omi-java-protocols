package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Price unit
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceUnit {

    /**
     * Yield
     */
    YIELD((short) 1),

    /**
     * Price
     */
    PRICE((short) 2),

    /**
     * Points
     */
    POINTS((short) 3),

    /**
     * Yield difference
     */
    YIELD_DIFFERENCE((short) 4),

    /**
     * IMM Index
     */
    IMM_INDEX((short) 5),

    /**
     * Basis points
     */
    BASIS_POINTS((short) 6),

    /**
     * Inverted yield
     */
    INVERTED_YIELD((short) 7),

    /**
     * Percentage of Nominal
     */
    PERCENTAGE_OF_NOMINAL((short) 8),

    /**
     * Dirty Price
     */
    DIRTY_PRICE((short) 9);

    private static final PriceUnit[] BY_WIRE = new PriceUnit[256];

    static {
        for (PriceUnit value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceUnit(short wire) {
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
    public static PriceUnit get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
