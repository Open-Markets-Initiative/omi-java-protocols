package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * The reason for this Order Restated message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderRestatementReason {

    /**
     * Cboe Market Close Cmc
     */
    CBOE_MARKET_CLOSE_CMC('C'),

    /**
     * Reload
     */
    RELOAD('L'),

    /**
     * Peg Or Price Sliding Reprice
     */
    PEG_OR_PRICE_SLIDING_REPRICE('P'),

    /**
     * Liquidity Updated
     */
    LIQUIDITY_UPDATED('Q'),

    /**
     * Reroute
     */
    REROUTE('R'),

    /**
     * Reduction Of Order Qty Due To Swp
     */
    REDUCTION_OF_ORDER_QTY_DUE_TO_SWP('S'),

    /**
     * Wash Or Mtp Decrement
     */
    WASH_OR_MTP_DECREMENT('W');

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
