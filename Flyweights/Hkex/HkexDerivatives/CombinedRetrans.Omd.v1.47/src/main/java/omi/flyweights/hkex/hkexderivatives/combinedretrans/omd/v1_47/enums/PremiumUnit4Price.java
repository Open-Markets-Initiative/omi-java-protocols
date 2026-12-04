package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums;

/**
 * The premium unit that describes the price unit in the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PremiumUnit4Price {

    /**
     * Price
     */
    PRICE((short) 1),

    /**
     * Yield
     */
    YIELD((short) 2),

    /**
     * Points
     */
    POINTS((short) 3),

    /**
     * Yield Diff
     */
    YIELD_DIFF((short) 4),

    /**
     * Imm Index
     */
    IMM_INDEX((short) 5),

    /**
     * Basis Points
     */
    BASIS_POINTS((short) 6),

    /**
     * Inverted Yield
     */
    INVERTED_YIELD((short) 7),

    /**
     * Percentage Of Nominal
     */
    PERCENTAGE_OF_NOMINAL((short) 8),

    /**
     * Dirty Price
     */
    DIRTY_PRICE((short) 9);

    private static final PremiumUnit4Price[] BY_WIRE = new PremiumUnit4Price[256];

    static {
        for (PremiumUnit4Price value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PremiumUnit4Price(short wire) {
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
    public static PremiumUnit4Price get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
