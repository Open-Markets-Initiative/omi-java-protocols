package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_0_10.enums;

/**
 * The reason for this Order Restated message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderRestatementReason {

    /**
     * Reduction Of Ord Qty Due To Equity Leg Reject
     */
    REDUCTION_OF_ORD_QTY_DUE_TO_EQUITY_LEG_REJECT('E'),

    /**
     * Represented On Floor
     */
    REPRESENTED_ON_FLOOR('F'),

    /**
     * Reload
     */
    RELOAD('L'),

    /**
     * Price Sliding Reprice
     */
    PRICE_SLIDING_REPRICE('P'),

    /**
     * Liquidity Updated
     */
    LIQUIDITY_UPDATED('Q'),

    /**
     * Reroute
     */
    REROUTE('R'),

    /**
     * Ship And Post
     */
    SHIP_AND_POST('S'),

    /**
     * Wash
     */
    WASH('W'),

    /**
     * Unsolicited Floor Action
     */
    UNSOLICITED_FLOOR_ACTION('f');

    private static final OrderRestatementReason[] BY_WIRE = new OrderRestatementReason[256];

    static {
        for (OrderRestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderRestatementReason(char wire) {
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
    public static OrderRestatementReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
