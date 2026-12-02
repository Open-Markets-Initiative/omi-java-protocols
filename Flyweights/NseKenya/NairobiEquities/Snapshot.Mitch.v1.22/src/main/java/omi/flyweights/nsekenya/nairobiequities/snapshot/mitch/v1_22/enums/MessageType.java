package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Used by the client to login to the Replay or Snapshot channel.
     */
    LOGIN_REQUEST_MESSAGE((short) 1),

    /**
     * Used by the server to accept or reject a login request to the Replay or Snapshot channel.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Used by the client to request for a snapshot of the current order book on the Snapshot channel.
     */
    SNAPSHOT_REQUEST_MESSAGE((short) 129),

    /**
     * Used by the server to respond to a snapshot request on the Snapshot channel.
     */
    SNAPSHOT_RESPONSE_MESSAGE((short) 130),

    /**
     * Used by the server to indicate that the transmission of an order book snapshot is complete.
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 131),

    /**
     * Used by the client to logout of the Replay or Snapshot channel.
     */
    LOGOUT_REQUEST_MESSAGE((short) 5),

    /**
     * Sent by the server for every second for which at least one application message is generated; its time is the reference for the nanosecond offsets of every other application message.
     */
    TIME_MESSAGE((short) 84),

    /**
     * Sent to indicate the start and end of the day.
     */
    SYSTEM_EVENT_MESSAGE((short) 83),

    /**
     * Used to disseminate information (e.g. symbol, segment, ISIN, underlying, etc.) on each instrument.
     */
    SYMBOL_DIRECTORY_MESSAGE((short) 82),

    /**
     * Indicates the trading session (e.g. pre-opening, regular trading, etc.) that currently applies to an instrument.
     */
    SYMBOL_STATUS_MESSAGE((short) 72),

    /**
     * Sent to indicate that an anonymous limit or market order is added to the order book.
     */
    ADD_ORDER_MESSAGE((short) 65),

    /**
     * Indicates that an attributable limit order is added to the order book. The identity of the submitting firm is included in the message.
     */
    ADD_ATTRIBUTED_ORDER_MESSAGE((short) 70),

    /**
     * Sent to indicate that the remainder of a displayed order is cancelled.
     */
    ORDER_DELETED_MESSAGE((short) 68),

    /**
     * Indicates that the displayed quantity or price of a displayed order has been updated, and whether the order has retained or lost its time priority.
     */
    ORDER_MODIFIED_MESSAGE((short) 85),

    /**
     * Sent to instruct recipients to remove all orders from the order book for the specified instrument.
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121),

    /**
     * Indicates that the displayed portion of an order is fully or partially filled at its displayed price. The executed quantity is included in the message.
     */
    ORDER_EXECUTED_MESSAGE((short) 69),

    /**
     * Sent if a displayed order is fully or partially filled at a price that is different from its displayed price, with an indication of whether the trade should update time and sales and statistics displays.
     */
    ORDER_EXECUTED_WITH_PRICE_SIZE_MESSAGE((short) 67),

    /**
     * Sent if the non-displayed portion of an iceberg order or a reserve order is fully or partially filled, or if the negotiated non-disclosed order in the block trade order book is executed.
     */
    TRADE_MESSAGE((short) 80),

    /**
     * Sent to report details of an auction (e.g. opening, closing, intra-day, etc.).
     */
    AUCTION_TRADE_MESSAGE((short) 81),

    /**
     * Sent to report the details of an off-book trade.
     */
    OFF_BOOK_TRADE_MESSAGE((short) 120),

    /**
     * Sent to indicate that a previously reported trade is cancelled.
     */
    TRADE_BREAK_MESSAGE((short) 66),

    /**
     * Sent to report the correction of the executed quantity of a trade.
     */
    TRADE_CORRECTION_MESSAGE((short) 96),

    /**
     * Sent on the Snapshot channel to retransmit the trades published on the Real-Time channel.
     */
    RECOVERY_TRADE_MESSAGE((short) 118),

    /**
     * Indicative auction information for an instrument; the document labels the message type Indicative Auction Info.
     */
    AUCTION_INFO_MESSAGE((short) 73),

    /**
     * Sent to disseminate the opening, closing and previous closing prices of an instrument.
     */
    STATISTICS_MESSAGE((short) 119),

    /**
     * Sent to disseminate the high, low, VWAP, volume, turnover and other statistics of an instrument for a sub book.
     */
    EXTENDED_STATISTICS_MESSAGE((short) 128),

    /**
     * Sent to disseminate the volume, turnover and trades of a market, sector or instrument type.
     */
    CONSOLIDATED_STATISTICS_MESSAGE((short) 100),

    /**
     * Sent to disseminate the value of an index.
     */
    INDEX_MESSAGE((short) 98),

    /**
     * Sent to disseminate the details of an All or None auction.
     */
    AON_INFO_MESSAGE((short) 101),

    /**
     * Sent to disseminate an announcement.
     */
    NEWS_MESSAGE((short) 117),

    /**
     * Communicates the addition of a new price point or a size update to an already published price point.
     */
    UPDATE_PRICE_POINT_MESSAGE((short) 115),

    /**
     * Communicates the removal of a price point.
     */
    DELETE_PRICE_POINT_MESSAGE((short) 114),

    /**
     * Communicates the best price and cumulative visible size of a side of an order book.
     */
    TOP_OF_BOOK_MESSAGE((short) 113);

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
