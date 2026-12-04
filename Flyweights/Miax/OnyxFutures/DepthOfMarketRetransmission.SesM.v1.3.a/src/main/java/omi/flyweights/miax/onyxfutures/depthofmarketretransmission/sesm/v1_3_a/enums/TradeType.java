package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Defines the TradeType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Outright Trade Between Two Simple Orders
     */
    OUTRIGHT_TRADE_BETWEEN_TWO_SIMPLE_ORDERS('O'),

    /**
     * Strategy Match Net Level Trade
     */
    STRATEGY_MATCH_NET_LEVEL_TRADE('S'),

    /**
     * Strategy Match Component Leg Trade
     */
    STRATEGY_MATCH_COMPONENT_LEG_TRADE('M'),

    /**
     * Complex Legging Derived Net Level Trade
     */
    COMPLEX_LEGGING_DERIVED_NET_LEVEL_TRADE('C'),

    /**
     * Complex Legging Derived Component Leg Trade
     */
    COMPLEX_LEGGING_DERIVED_COMPONENT_LEG_TRADE('L'),

    /**
     * Adjusted Late Manual Trade
     */
    ADJUSTED_LATE_MANUAL_TRADE('A');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
