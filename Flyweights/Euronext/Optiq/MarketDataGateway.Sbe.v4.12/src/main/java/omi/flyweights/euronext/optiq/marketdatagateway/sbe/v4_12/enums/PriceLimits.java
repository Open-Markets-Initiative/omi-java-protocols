package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.enums;

/**
 * priceLimits
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriceLimits {

    /**
     * Price_Limits_Enabled___Normal
     */
    PRICE_LIMITS_ENABLED_NORMAL((short) 1),

    /**
     * Price_Limits_Enabled___Wide
     */
    PRICE_LIMITS_ENABLED_WIDE((short) 2),

    /**
     * Price_Limits_Enabled___Widest
     */
    PRICE_LIMITS_ENABLED_WIDEST((short) 3),

    /**
     * Price_Limits_Disabled
     */
    PRICE_LIMITS_DISABLED((short) 4),

    /**
     * priceLimits
     */
    NO_VALUE((short) 255);

    private static final PriceLimits[] BY_WIRE = new PriceLimits[256];

    static {
        for (PriceLimits value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriceLimits(short wire) {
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
    public static PriceLimits get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
