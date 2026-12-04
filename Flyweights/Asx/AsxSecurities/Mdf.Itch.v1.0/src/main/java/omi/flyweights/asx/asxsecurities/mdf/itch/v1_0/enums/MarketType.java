package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Market type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Stock
     */
    STOCK((short) 1),

    /**
     * Fixed Income
     */
    FIXED_INCOME((short) 2),

    /**
     * Currency
     */
    CURRENCY((short) 3),

    /**
     * Power/Energy
     */
    POWER_ENERGY((short) 4),

    /**
     * Commodity
     */
    COMMODITY((short) 5),

    /**
     * Payment
     */
    PAYMENT((short) 6),

    /**
     * Index
     */
    INDEX((short) 7),

    /**
     * General
     */
    GENERAL((short) 8);

    private static final MarketType[] BY_WIRE = new MarketType[256];

    static {
        for (MarketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketType(short wire) {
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
    public static MarketType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
