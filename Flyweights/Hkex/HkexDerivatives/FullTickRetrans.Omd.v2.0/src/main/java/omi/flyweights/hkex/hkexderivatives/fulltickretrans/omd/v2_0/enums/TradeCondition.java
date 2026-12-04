package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.enums;

/**
 * The condition in which a trade was executed
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCondition {

    /**
     * Na
     */
    NA((short) 0),

    /**
     * Explicit Order Vs Explicit Order
     */
    EXPLICIT_ORDER_VS_EXPLICIT_ORDER((short) 1),

    /**
     * Explicit Order Vs Implied Order
     */
    EXPLICIT_ORDER_VS_IMPLIED_ORDER((short) 2),

    /**
     * Implied Order Vs Explicit Order
     */
    IMPLIED_ORDER_VS_EXPLICIT_ORDER((short) 3),

    /**
     * Implied Order Vs Implied Order
     */
    IMPLIED_ORDER_VS_IMPLIED_ORDER((short) 4),

    /**
     * Exchange Reported On Behalf Trade
     */
    EXCHANGE_REPORTED_ON_BEHALF_TRADE((short) 5);

    private static final TradeCondition[] BY_WIRE = new TradeCondition[256];

    static {
        for (TradeCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeCondition(short wire) {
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
    public static TradeCondition get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
