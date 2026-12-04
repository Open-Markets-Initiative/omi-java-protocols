package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.enums;

/**
 * Type of the underlying
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UnderlyingType {

    /**
     * Stock
     */
    STOCK((short) 1),

    /**
     * Currency
     */
    CURRENCY((short) 2),

    /**
     * Interest Rate
     */
    INTEREST_RATE((short) 3),

    /**
     * Energy
     */
    ENERGY((short) 4),

    /**
     * Soft And Agrics
     */
    SOFT_AND_AGRICS((short) 5),

    /**
     * Metal
     */
    METAL((short) 6),

    /**
     * Stock Index
     */
    STOCK_INDEX((short) 7),

    /**
     * Currency Index
     */
    CURRENCY_INDEX((short) 8),

    /**
     * Interest Rate Index
     */
    INTEREST_RATE_INDEX((short) 9),

    /**
     * Energy Index
     */
    ENERGY_INDEX((short) 10),

    /**
     * Softs And Agrics Index
     */
    SOFTS_AND_AGRICS_INDEX((short) 11),

    /**
     * Metal Index
     */
    METAL_INDEX((short) 12);

    private static final UnderlyingType[] BY_WIRE = new UnderlyingType[256];

    static {
        for (UnderlyingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UnderlyingType(short wire) {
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
    public static UnderlyingType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
