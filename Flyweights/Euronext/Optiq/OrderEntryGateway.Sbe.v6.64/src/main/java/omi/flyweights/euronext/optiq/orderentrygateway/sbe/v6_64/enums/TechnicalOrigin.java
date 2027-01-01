package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums;

/**
 * technicalOrigin
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TechnicalOrigin {

    /**
     * Index_trading_arbitrage
     */
    INDEX_TRADING_ARBITRAGE((short) 1),

    /**
     * Portfolio_strategy
     */
    PORTFOLIO_STRATEGY((short) 2),

    /**
     * Unwind_order
     */
    UNWIND_ORDER((short) 3),

    /**
     * Other_orders__default
     */
    OTHER_ORDERS_DEFAULT((short) 4),

    /**
     * Cross_margining
     */
    CROSS_MARGINING((short) 5),

    /**
     * technicalOrigin
     */
    NO_VALUE((short) 255);

    private static final TechnicalOrigin[] BY_WIRE = new TechnicalOrigin[256];

    static {
        for (TechnicalOrigin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TechnicalOrigin(short wire) {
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
    public static TechnicalOrigin get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
