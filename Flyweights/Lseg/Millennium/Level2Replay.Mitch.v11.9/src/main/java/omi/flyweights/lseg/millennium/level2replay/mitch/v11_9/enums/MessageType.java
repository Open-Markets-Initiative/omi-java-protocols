package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Used by the client to log in to the replay channel.
     */
    LOGIN_REQUEST_MESSAGE((short) 1),

    /**
     * Used by the server to accept or reject a login request.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Used by the client to request the retransmission of messages published on the multicast channel.
     */
    REPLAY_REQUEST_MESSAGE((short) 3),

    /**
     * Used by the server to accept or reject a replay request.
     */
    REPLAY_RESPONSE_MESSAGE((short) 4),

    /**
     * Used by the client to log out of the replay channel.
     */
    LOGOUT_REQUEST_MESSAGE((short) 5),

    /**
     * Sent by the server for every second for which at least one application message is generated.
     */
    TIME_MESSAGE((short) 84),

    /**
     * Sent to indicate the start and end of the day.
     */
    SYSTEM_EVENT_MESSAGE((short) 83),

    /**
     * Used to disseminate information (symbol, segment, ISIN, underlying, etc.) on each instrument
     */
    SYMBOL_DIRECTORY_MESSAGE((short) 82),

    /**
     * Indicates the trading session (pre-opening, regular trading, etc.) that currently applies to an instrument.
     */
    SYMBOL_STATUS_MESSAGE((short) 72),

    /**
     * Sent to indicate that an anonymous limit or market order is added to the order book.
     */
    ADD_ORDER_MESSAGE((short) 65),

    /**
     * Indicates that a named order is added to the order book.
     */
    ADD_ATTRIBUTED_ORDER_MESSAGE((short) 70),

    /**
     * Sent to indicate that the remainder of a displayed order is cancelled.
     */
    ORDER_DELETED_MESSAGE((short) 68),

    /**
     * Indicates that the displayed quantity or price of a displayed order has been updated.
     */
    ORDER_MODIFIED_MESSAGE((short) 85),

    /**
     * Sent to instruct recipients to remove all orders from the order book for the specified instrument.
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121),

    /**
     * Indicates that the displayed portion of an order is fully or partially filled at its displayed price.
     */
    ORDER_EXECUTED_MESSAGE((short) 69),

    /**
     * Sent if a displayed order is fully or partially filled at a price that is different from its displayed price.
     */
    ORDER_EXECUTED_WITH_PRICE_SIZE_MESSAGE((short) 67),

    /**
     * Sent if a non-display order is fully or partially filled.
     */
    TRADE_MESSAGE((short) 80),

    /**
     * Sent to report details of an auction
     */
    AUCTION_TRADE_MESSAGE((short) 81),

    /**
     * 9 Used to disseminate the indicative auction price and the tradable quantity and imbalance at this price.
     */
    AUCTION_INFO_MESSAGE((short) 73),

    /**
     * Used to disseminate official Opening and Closing prices
     */
    STATISTICS_MESSAGE((short) 119),

    /**
     * Used to disseminate top of book changes when the instrument is in a scheduled level 1 only auction.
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
