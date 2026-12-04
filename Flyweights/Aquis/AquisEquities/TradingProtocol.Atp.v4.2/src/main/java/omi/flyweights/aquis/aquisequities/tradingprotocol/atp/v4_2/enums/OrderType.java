package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_2.enums;

/**
 * Order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Limit Order
     */
    LIMIT_ORDER((short) 1),

    /**
     * Auction On Demand Limit Order
     */
    AUCTION_ON_DEMAND_LIMIT_ORDER((short) 2),

    /**
     * Auction On Demand Mid Pegged Limit
     */
    AUCTION_ON_DEMAND_MID_PEGGED_LIMIT((short) 3),

    /**
     * Auction On Demand Near Touch Pegged
     */
    AUCTION_ON_DEMAND_NEAR_TOUCH_PEGGED((short) 4),

    /**
     * Market At Close
     */
    MARKET_AT_CLOSE((short) 6),

    /**
     * Post-Only Cancel Replace (POCR)
     */
    POST_ONLY_CANCEL_REPLACE((short) 8),

    /**
     * Post-Only (PO)
     */
    POST_ONLY((short) 9),

    /**
     * Restricted Pocr Order
     */
    RESTRICTED_POCR_ORDER((short) 10),

    /**
     * Restricted Post Only Order
     */
    RESTRICTED_POST_ONLY_ORDER((short) 11),

    /**
     * Non-display Aquis Matching Pool (AMP) order
     */
    NON_DISPLAY_AQUIS_MATCHING_POOL_ORDER((short) 12),

    /**
     * Aquis Smart Mid
     */
    AQUIS_SMART_MID((short) 19);

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderType(short wire) {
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
    public static OrderType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
