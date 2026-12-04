package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Sent by the client to log in to the market data gateway.
     */
    LOGIN_REQUEST_MESSAGE((short) 1),

    /**
     * Sent by the client on the replay channel to request retransmission of a range of messages.
     */
    REPLAY_REQUEST_MESSAGE((short) 3),

    /**
     * Sent by the client on the recovery channel to request a snapshot of current state.
     */
    SNAPSHOT_REQUEST_MESSAGE((short) 129),

    /**
     * Sent by the client to log out of the market data gateway. Carries no fields beyond the message header.
     */
    LOGOUT_REQUEST_MESSAGE((short) 5),

    /**
     * Sent by the server in response to a Login Request.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2),

    /**
     * Sent by the server in response to a Replay Request.
     */
    REPLAY_RESPONSE_MESSAGE((short) 4),

    /**
     * Sent by the server in response to a Snapshot Request.
     */
    SNAPSHOT_RESPONSE_MESSAGE((short) 130),

    /**
     * Sent by the server to mark the end of a snapshot.
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 131),

    /**
     * Sent for every second in which at least one application message is generated. All subsequent messages carry a nanosecond offset from this time.
     */
    TIME_MESSAGE((short) 84),

    /**
     * Sent to signal the start and end of the trading day.
     */
    SYSTEM_EVENT_MESSAGE((short) 83),

    /**
     * Disseminates the reference data of each instrument carried on the feed. The six fields from Leg 1 Symbol onward are published only on the derivative market data groups; on the equity market data groups the message ends after Corporate Action.
     */
    SYMBOL_DIRECTORY_MESSAGE((short) 82),

    /**
     * Disseminates a change in the trading status of an instrument.
     */
    SYMBOL_STATUS_MESSAGE((short) 72),

    /**
     * Sent when an order is added to the order book.
     */
    ADD_ORDER_MESSAGE((short) 65),

    /**
     * Sent when an order carrying the identity of the submitting firm is added to the order book.
     */
    ADD_ATTRIBUTED_ORDER_MESSAGE((short) 70),

    /**
     * Sent when an order is removed from the order book.
     */
    ORDER_DELETED_MESSAGE((short) 68),

    /**
     * Sent when the quantity or price of an order on the book changes.
     */
    ORDER_MODIFIED_MESSAGE((short) 85),

    /**
     * Sent to instruct the recipient to discard every order held for an instrument on the named book.
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121),

    /**
     * Sent when an order on the book executes in full or in part at its display price.
     */
    ORDER_EXECUTED_MESSAGE((short) 69),

    /**
     * Sent when an order on the book executes at a price other than its display price, or when the execution is not printable.
     */
    ORDER_EXECUTED_WITH_PRICE_SIZE_MESSAGE((short) 67),

    /**
     * Sent for a trade that does not result from an order resting on a displayed order book.
     */
    TRADE_MESSAGE((short) 80),

    /**
     * Sent for a trade that results from an auction uncrossing.
     */
    AUCTION_TRADE_MESSAGE((short) 81),

    /**
     * Sent for a trade agreed away from the order book and reported to the exchange.
     */
    OFF_BOOK_TRADE_MESSAGE((short) 120),

    /**
     * Sent on the recovery channel in place of the individual trade messages, carrying every trade shape in one layout.
     */
    RECOVERY_TRADE_MESSAGE((short) 118),

    /**
     * Disseminates the indicative price and paired quantity of an instrument in an auction call.
     */
    AUCTION_INFO_MESSAGE((short) 73),

    /**
     * Disseminates the opening or closing price of an instrument.
     */
    STATISTICS_MESSAGE((short) 119),

    /**
     * Disseminates the intraday statistics of an instrument. Values that are not set or have been withdrawn are negative, except Volume and Number of Trades which are zero.
     */
    EXTENDED_STATISTICS_MESSAGE((short) 128),

    /**
     * Carries an exchange announcement and the instruments it relates to.
     */
    NEWS_MESSAGE((short) 117),

    /**
     * Disseminates the best price on one side of an instrument for recipients that do not maintain an order by order book.
     */
    TOP_OF_BOOK_MESSAGE((short) 113),

    /**
     * Disseminates the indicative bid and offer of a request for quote.
     */
    INDICATIVE_QUOTE_INFO_MESSAGE((short) 105);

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
