package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_38.enums;

/**
 * tradingPolicy
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingPolicy {

    /**
     * Price_Explicit_Time
     */
    PRICE_EXPLICIT_TIME((short) 1),

    /**
     * Price_Pro_Rata
     */
    PRICE_PRO_RATA((short) 2),

    /**
     * tradingPolicy
     */
    NO_VALUE((short) 255);

    private static final TradingPolicy[] BY_WIRE = new TradingPolicy[256];

    static {
        for (TradingPolicy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingPolicy(short wire) {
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
    public static TradingPolicy get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
