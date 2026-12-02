package omi.flyweights.cboe.c1options.multicastdepthofbook.pitch.v2_41_64.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary.
     */
    OX_TIME_REFERENCE_MESSAGE((short) 177),

    /**
     * A Time message is immediately generated and sent when there is a PITCH event for a given clock second
     */
    OX_TIME_MESSAGE((short) 32),

    /**
     * The Unit Clear message instructs feed recipients to clear all orders for the Cboe book in the unit specified in the Sequenced Unit Header
     */
    OX_UNIT_CLEAR_MESSAGE((short) 151),

    /**
     * The Transaction Begin message indicates any subsequent messages, up to the accompanying Transaction End message, are all part of the same transaction block.
     */
    OX_TRANSACTION_BEGIN_MESSAGE((short) 188),

    /**
     * The Transaction End message indicates that a transaction indicated by a previous Transaction Begin message has completed.
     */
    OX_TRANSACTION_END_MESSAGE((short) 189),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book
     */
    OX_ADD_ORDER_LONG_MESSAGE((short) 33),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book
     */
    OX_ADD_ORDER_SHORT_MESSAGE((short) 34),

    /**
     * An Add Order message represents a newly accepted visible order on the Cboe book. Expanded version accommodates larger symbol sizes possible through the ISRA plan.
     */
    OX_ADD_ORDER_EXPANDED_MESSAGE((short) 47),

    /**
     * Order Executed messages are sent when a visible order on the Cboe book is executed in whole or in part
     */
    OX_ORDER_EXECUTED_MESSAGE((short) 35),

    /**
     * Order Executed at Price/Size messages are sent when a visible order on the Cboe book is executed in whole or in part at a different price than the limit price on the original Add Order message or the limit order price in the latest Modify Order message referencing the Order Id
     */
    OX_ORDER_EXECUTED_AT_PRICE_SIZE_MESSAGE((short) 36),

    /**
     * Reduce Size messages are sent when a visible order on the Cboe book is partially reduced
     */
    OX_REDUCE_SIZE_LONG_MESSAGE((short) 37),

    /**
     * Reduce Size messages are sent when a visible order on the Cboe book is partially reduced
     */
    OX_REDUCE_SIZE_SHORT_MESSAGE((short) 38),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
     */
    OX_MODIFY_ORDER_LONG_MESSAGE((short) 39),

    /**
     * The Modify Order message is sent whenever an open order is visibly modified. The Order Id refers to the Order Id of the original Add Order message.
     */
    OX_MODIFY_ORDER_SHORT_MESSAGE((short) 40),

    /**
     * The Delete Order message is sent whenever a booked order is cancelled or leaves the order book
     */
    OX_DELETE_ORDER_MESSAGE((short) 41),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers
     */
    OX_TRADE_LONG_MESSAGE((short) 42),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers
     */
    OX_TRADE_SHORT_MESSAGE((short) 43),

    /**
     * The Trade message provides information about executions of non-displayed orders on the Cboe book and routed executions to other trading centers. Expanded version accommodates larger symbol sizes possible through the ISRA plan.
     */
    OX_TRADE_EXPANDED_MESSAGE((short) 48),

    /**
     * The Trade Break message is sent whenever an execution on Cboe is broken
     */
    OX_TRADE_BREAK_MESSAGE((short) 44),

    /**
     * The End of Session message is sent for each unit when the unit shuts down
     */
    OX_END_OF_SESSION((short) 45),

    /**
     * A Symbol Mapping message is used to map the 6 character multicast feed symbol field to an OSI symbol and Underlying. These messages are not sequenced and are sent continuously through the day at variable rates as bandwidth allows.
     */
    OX_SYMBOL_MAPPING_MESSAGE((short) 46),

    /**
     * The Trading Status message is used to indicate the current trading status of a security
     */
    OX_TRADING_STATUS_MESSAGE((short) 49),

    /**
     * The Width Update message is used to communicate opening quote width multiplier. This message will be sent in the event that the exchange decides to change the quote width multiplier on a per underlying basis.
     */
    OX_WIDTH_UPDATE_MESSAGE((short) 210),

    /**
     * Options Auction Update messages are used to disseminate price and size information and Composite Market bid and offer prices during Opening and Re-Opening (halt) auctions on the Cboe Options Exchange.
     */
    OX_OPTIONS_AUCTION_UPDATE_MESSAGE((short) 209),

    /**
     * Auction Summary messages are used to disseminate the results of an auction, including Opening and Re-Opening on the Cboe Options Exchange
     */
    OX_AUCTION_SUMMARY_MESSAGE((short) 150),

    /**
     * Auction Notification messages are used to disseminate order details of an auction. Auctions will be available for a defined period of time known as the exposure period.
     */
    OX_AUCTION_NOTIFICATION_MESSAGE((short) 173),

    /**
     * Auction Cancel messages are used to disseminate the cancelation of an earlier Auction Notification message.
     */
    OX_AUCTION_CANCEL_MESSAGE((short) 174),

    /**
     * Auction Trade messages are used to disseminate executions resulting from an options auction.
     */
    OX_AUCTION_TRADE_MESSAGE((short) 175),

    /**
     * The SOQ Strike Range Update message is only available on the C1 Exchange. This message disseminates the minimum and maximum strike prices of the strike price range used to calculate the Special Opening Quote (SOQ) on a Volatility Settlement date.
     */
    OX_SOQ_STRIKE_RANGE_UPDATE_MESSAGE((short) 157),

    /**
     * The Constituent Symbol Mapping message is only available on the C1 Exchange. This message is used to communicate which options series are Constituent Series in a Volatility Settlement Special Opening Quote (SOQ).
     */
    OX_CONSTITUENT_SYMBOL_MAPPING_MESSAGE((short) 158);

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
