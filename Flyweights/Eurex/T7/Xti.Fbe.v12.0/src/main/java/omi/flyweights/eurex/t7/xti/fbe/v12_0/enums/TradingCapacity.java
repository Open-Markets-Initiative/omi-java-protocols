package omi.flyweights.eurex.t7.xti.fbe.v12_0.enums;

/**
 * Defines the TradingCapacity values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingCapacity {

    /**
     * Customer (Agency)
     */
    CUSTOMER((short) 1),

    /**
     * Issuer/Liquidity Provider
     */
    BROKER_DEALER((short) 3),

    /**
     * Principal (Proprietary)
     */
    PRINCIPAL((short) 5),

    /**
     * Market Maker
     */
    MARKET_MAKER((short) 6),

    /**
     * Riskless Principal
     */
    RISKLESS_PRINCIPAL((short) 9),

    /**
     * Retail Customer (Agency)
     */
    RETAIL_CUSTOMER((short) 10),

    /**
     * Retail Market Maker
     */
    RETAIL_MARKET_MAKER((short) 11),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TradingCapacity[] BY_WIRE = new TradingCapacity[256];

    static {
        for (TradingCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingCapacity(short wire) {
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
    public static TradingCapacity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
