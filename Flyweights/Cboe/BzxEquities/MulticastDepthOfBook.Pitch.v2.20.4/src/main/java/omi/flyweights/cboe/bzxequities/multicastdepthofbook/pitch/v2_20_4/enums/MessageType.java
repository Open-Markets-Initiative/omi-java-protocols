package omi.flyweights.cboe.bzxequities.multicastdepthofbook.pitch.v2_20_4.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Time message
     */
    TIME_MESSAGE((short) 32),

    /**
     * Unit Clear message
     */
    UNIT_CLEAR_MESSAGE((short) 151),

    /**
     * Add Order message (long)
     */
    ADD_ORDER_LONG_MESSAGE((short) 33),

    /**
     * Add Order message (short)
     */
    ADD_ORDER_SHORT_MESSAGE((short) 34),

    /**
     * Add Order message (expanded)
     */
    ADD_ORDER_EXPANDED_MESSAGE((short) 47),

    /**
     * Order Executed message
     */
    ORDER_EXECUTED_MESSAGE((short) 35),

    /**
     * Order Executed at Price/Size
     */
    ORDER_EXECUTED_AT_PRICE_SIZE_MESSAGE((short) 36),

    /**
     * Reduce Size message (long)
     */
    REDUCE_SIZE_LONG_MESSAGE((short) 37),

    /**
     * Reduce Size message (short)
     */
    REDUCE_SIZE_SHORT_MESSAGE((short) 38),

    /**
     * Modify Order message (long)
     */
    MODIFY_ORDER_LONG_MESSAGE((short) 39),

    /**
     * Modify Order message (short)
     */
    MODIFY_ORDER_SHORT_MESSAGE((short) 40),

    /**
     * Delete Order message
     */
    DELETE_ORDER_MESSAGE((short) 41),

    /**
     * Trade message (long)
     */
    TRADE_LONG_MESSAGE((short) 42),

    /**
     * Trade message (short)
     */
    TRADE_SHORT_MESSAGE((short) 43),

    /**
     * Trade message (long)
     */
    TRADE_EXPANDED_MESSAGE((short) 48),

    /**
     * Trade Break message
     */
    TRADE_BREAK_MESSAGE((short) 44),

    /**
     * End of Session message
     */
    END_OF_SESSION_MESSAGE((short) 45),

    /**
     * Symbol Mapping message
     */
    SYMBOL_MAPPING_MESSAGE((short) 46),

    /**
     * Trading Status message
     */
    TRADING_STATUS_MESSAGE((short) 49),

    /**
     * Auction Update message
     */
    AUCTION_UPDATE_MESSAGE((short) 149),

    /**
     * Auction Summary message
     */
    AUCTION_SUMMARY_MESSAGE((short) 150),

    /**
     * Retail Price Improvement message
     */
    RETAIL_PRICE_IMPROVEMENT_MESSAGE((short) 152);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageType(short wire) {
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
    public static MessageType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
