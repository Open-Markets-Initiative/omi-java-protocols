package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums;

/**
 * orderType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Market
     */
    MARKET((short) 1),

    /**
     * Limit
     */
    LIMIT((short) 2),

    /**
     * Stop_market_or_Stop_market_on_quote
     */
    STOP_MARKET_OR_STOP_MARKET_ON_QUOTE((short) 3),

    /**
     * Stop_limit_or_Stop_limit_on_quote
     */
    STOP_LIMIT_OR_STOP_LIMIT_ON_QUOTE((short) 4),

    /**
     * Primary_Peg
     */
    PRIMARY_PEG((short) 5),

    /**
     * Market_to_limit
     */
    MARKET_TO_LIMIT((short) 6),

    /**
     * Market_Peg
     */
    MARKET_PEG((short) 7),

    /**
     * Mid_Point_Peg
     */
    MID_POINT_PEG((short) 8),

    /**
     * Average_Price
     */
    AVERAGE_PRICE((short) 9),

    /**
     * Iceberg
     */
    ICEBERG((short) 10),

    /**
     * Implied
     */
    IMPLIED((short) 12),

    /**
     * Post_trade_Implied
     */
    POST_TRADE_IMPLIED((short) 13),

    /**
     * Auction_Volume_Discovery
     */
    AUCTION_VOLUME_DISCOVERY((short) 14);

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
