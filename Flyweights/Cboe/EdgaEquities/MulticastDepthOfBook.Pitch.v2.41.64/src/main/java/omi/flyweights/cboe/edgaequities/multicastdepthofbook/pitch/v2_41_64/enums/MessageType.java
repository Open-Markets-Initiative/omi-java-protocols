package omi.flyweights.cboe.edgaequities.multicastdepthofbook.pitch.v2_41_64.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * A Time message is immediately generated and sent when there is a PITCH event for a given clock second
     */
    EQ_TIME_MESSAGE((short) 32),

    /**
     * The Unit Clear message instructs feed recipients to clear all orders for the Cboe book in the unit specified in the Sequenced Unit Header
     */
    EQ_UNIT_CLEAR_MESSAGE((short) 151),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book
     */
    EQ_ADD_ORDER_LONG_MESSAGE((short) 33),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book
     */
    EQ_ADD_ORDER_SHORT_MESSAGE((short) 34),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book. Expanded version accommodates larger symbol sizes possible through the ISRA plan.
     */
    EQ_ADD_ORDER_EXPANDED_MESSAGE((short) 47),

    /**
     * Order Executed messages are sent when a visible order on the Cboe book is executed in whole or in part
     */
    EQ_ORDER_EXECUTED_MESSAGE((short) 35),

    /**
     * Order Executed at Price/Size messages are sent when a visible order on the Cboe book is executed in whole or in part at a different price than the limit price on the original Add Order message or the limit order price in the latest Modify Order message referencing the Order Id
     */
    EQ_ORDER_EXECUTED_AT_PRICE_SIZE_MESSAGE((short) 36),

    /**
     * Reduce Size messages are sent when a visible order on the Cboe book is partially reduced
     */
    EQ_REDUCE_SIZE_LONG_MESSAGE((short) 37),

    /**
     * Reduce Size messages are sent when a visible order on the Cboe book is partially reduced
     */
    EQ_REDUCE_SIZE_SHORT_MESSAGE((short) 38),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
     */
    EQ_MODIFY_ORDER_LONG_MESSAGE((short) 39),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
     */
    EQ_MODIFY_ORDER_SHORT_MESSAGE((short) 40),

    /**
     * The Delete Order message is sent whenever a booked order is cancelled or leaves the order book
     */
    EQ_DELETE_ORDER_MESSAGE((short) 41),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers
     */
    EQ_TRADE_LONG_MESSAGE((short) 42),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers
     */
    EQ_TRADE_SHORT_MESSAGE((short) 43),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers. Expanded version accommodates larger symbol sizes possible through the ISRA plan.
     */
    EQ_TRADE_EXPANDED_MESSAGE((short) 48),

    /**
     * The Trade Break message is sent whenever an execution on Cboe is broken
     */
    EQ_TRADE_BREAK_MESSAGE((short) 44),

    /**
     * The End of Session message is sent for each unit when the unit shuts down
     */
    EQ_END_OF_SESSION((short) 45),

    /**
     * The Trading Status message is used to indicate the current trading status of a security
     */
    EQ_TRADING_STATUS_MESSAGE((short) 49),

    /**
     * Auction Update messages are used to disseminate Cboe price and size information during auctions for Cboe listed securities and for Cboe Market Close crosses on BZX, and for Periodic Auctions on BYX
     */
    EQ_AUCTION_UPDATE_MESSAGE((short) 149),

    /**
     * Auction Summary messages are used to disseminate the results of an auction of a Cboe listed security on BZX, and for Periodic Auctions on BYX
     */
    EQ_AUCTION_SUMMARY_MESSAGE((short) 150),

    /**
     * This message is a Retail Liquidity Indicator (RLI) that includes symbol and side, but not price and size. BYX Only.
     */
    EQ_RETAIL_PRICE_IMPROVEMENT_MESSAGE((short) 152);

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
