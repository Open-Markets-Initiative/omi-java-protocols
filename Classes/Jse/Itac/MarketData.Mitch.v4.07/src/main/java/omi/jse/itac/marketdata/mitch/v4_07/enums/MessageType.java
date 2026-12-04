package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Sent by the client to log in to the market data gateway.
     */
    LOGIN_REQUEST_MESSAGE((short) 1, "Sent by the client to log in to the market data gateway."),

    /**
     * Sent by the client on the replay channel to request retransmission of a range of messages.
     */
    REPLAY_REQUEST_MESSAGE((short) 3, "Sent by the client on the replay channel to request retransmission of a range of messages."),

    /**
     * Sent by the client on the recovery channel to request a snapshot of current state.
     */
    SNAPSHOT_REQUEST_MESSAGE((short) 129, "Sent by the client on the recovery channel to request a snapshot of current state."),

    /**
     * Sent by the client to log out of the market data gateway. Carries no fields beyond the message header.
     */
    LOGOUT_REQUEST_MESSAGE((short) 5, "Sent by the client to log out of the market data gateway. Carries no fields beyond the message header."),

    /**
     * Sent by the server in response to a Login Request.
     */
    LOGIN_RESPONSE_MESSAGE((short) 2, "Sent by the server in response to a Login Request."),

    /**
     * Sent by the server in response to a Replay Request.
     */
    REPLAY_RESPONSE_MESSAGE((short) 4, "Sent by the server in response to a Replay Request."),

    /**
     * Sent by the server in response to a Snapshot Request.
     */
    SNAPSHOT_RESPONSE_MESSAGE((short) 130, "Sent by the server in response to a Snapshot Request."),

    /**
     * Sent by the server to mark the end of a snapshot.
     */
    SNAPSHOT_COMPLETE_MESSAGE((short) 131, "Sent by the server to mark the end of a snapshot."),

    /**
     * Sent for every second in which at least one application message is generated. All subsequent messages carry a nanosecond offset from this time.
     */
    TIME_MESSAGE((short) 84, "Sent for every second in which at least one application message is generated. All subsequent messages carry a nanosecond offset from this time."),

    /**
     * Sent to signal the start and end of the trading day.
     */
    SYSTEM_EVENT_MESSAGE((short) 83, "Sent to signal the start and end of the trading day."),

    /**
     * Disseminates the reference data of each instrument carried on the feed. The six fields from Leg 1 Symbol onward are published only on the derivative market data groups; on the equity market data groups the message ends after Corporate Action.
     */
    SYMBOL_DIRECTORY_MESSAGE((short) 82, "Disseminates the reference data of each instrument carried on the feed. The six fields from Leg 1 Symbol onward are published only on the derivative market data groups; on the equity market data groups the message ends after Corporate Action."),

    /**
     * Disseminates a change in the trading status of an instrument.
     */
    SYMBOL_STATUS_MESSAGE((short) 72, "Disseminates a change in the trading status of an instrument."),

    /**
     * Sent when an order is added to the order book.
     */
    ADD_ORDER_MESSAGE((short) 65, "Sent when an order is added to the order book."),

    /**
     * Sent when an order carrying the identity of the submitting firm is added to the order book.
     */
    ADD_ATTRIBUTED_ORDER_MESSAGE((short) 70, "Sent when an order carrying the identity of the submitting firm is added to the order book."),

    /**
     * Sent when an order is removed from the order book.
     */
    ORDER_DELETED_MESSAGE((short) 68, "Sent when an order is removed from the order book."),

    /**
     * Sent when the quantity or price of an order on the book changes.
     */
    ORDER_MODIFIED_MESSAGE((short) 85, "Sent when the quantity or price of an order on the book changes."),

    /**
     * Sent to instruct the recipient to discard every order held for an instrument on the named book.
     */
    ORDER_BOOK_CLEAR_MESSAGE((short) 121, "Sent to instruct the recipient to discard every order held for an instrument on the named book."),

    /**
     * Sent when an order on the book executes in full or in part at its display price.
     */
    ORDER_EXECUTED_MESSAGE((short) 69, "Sent when an order on the book executes in full or in part at its display price."),

    /**
     * Sent when an order on the book executes at a price other than its display price, or when the execution is not printable.
     */
    ORDER_EXECUTED_WITH_PRICE_SIZE_MESSAGE((short) 67, "Sent when an order on the book executes at a price other than its display price, or when the execution is not printable."),

    /**
     * Sent for a trade that does not result from an order resting on a displayed order book.
     */
    TRADE_MESSAGE((short) 80, "Sent for a trade that does not result from an order resting on a displayed order book."),

    /**
     * Sent for a trade that results from an auction uncrossing.
     */
    AUCTION_TRADE_MESSAGE((short) 81, "Sent for a trade that results from an auction uncrossing."),

    /**
     * Sent for a trade agreed away from the order book and reported to the exchange.
     */
    OFF_BOOK_TRADE_MESSAGE((short) 120, "Sent for a trade agreed away from the order book and reported to the exchange."),

    /**
     * Sent on the recovery channel in place of the individual trade messages, carrying every trade shape in one layout.
     */
    RECOVERY_TRADE_MESSAGE((short) 118, "Sent on the recovery channel in place of the individual trade messages, carrying every trade shape in one layout."),

    /**
     * Disseminates the indicative price and paired quantity of an instrument in an auction call.
     */
    AUCTION_INFO_MESSAGE((short) 73, "Disseminates the indicative price and paired quantity of an instrument in an auction call."),

    /**
     * Disseminates the opening or closing price of an instrument.
     */
    STATISTICS_MESSAGE((short) 119, "Disseminates the opening or closing price of an instrument."),

    /**
     * Disseminates the intraday statistics of an instrument. Values that are not set or have been withdrawn are negative, except Volume and Number of Trades which are zero.
     */
    EXTENDED_STATISTICS_MESSAGE((short) 128, "Disseminates the intraday statistics of an instrument. Values that are not set or have been withdrawn are negative, except Volume and Number of Trades which are zero."),

    /**
     * Carries an exchange announcement and the instruments it relates to.
     */
    NEWS_MESSAGE((short) 117, "Carries an exchange announcement and the instruments it relates to."),

    /**
     * Disseminates the best price on one side of an instrument for recipients that do not maintain an order by order book.
     */
    TOP_OF_BOOK_MESSAGE((short) 113, "Disseminates the best price on one side of an instrument for recipients that do not maintain an order by order book."),

    /**
     * Disseminates the indicative bid and offer of a request for quote.
     */
    INDICATIVE_QUOTE_INFO_MESSAGE((short) 105, "Disseminates the indicative bid and offer of a request for quote.");

    private final short wire;

    private final String description;

    MessageType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MessageType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LOGIN_REQUEST_MESSAGE);
            case 3 -> Optional.of(REPLAY_REQUEST_MESSAGE);
            case 129 -> Optional.of(SNAPSHOT_REQUEST_MESSAGE);
            case 5 -> Optional.of(LOGOUT_REQUEST_MESSAGE);
            case 2 -> Optional.of(LOGIN_RESPONSE_MESSAGE);
            case 4 -> Optional.of(REPLAY_RESPONSE_MESSAGE);
            case 130 -> Optional.of(SNAPSHOT_RESPONSE_MESSAGE);
            case 131 -> Optional.of(SNAPSHOT_COMPLETE_MESSAGE);
            case 84 -> Optional.of(TIME_MESSAGE);
            case 83 -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 82 -> Optional.of(SYMBOL_DIRECTORY_MESSAGE);
            case 72 -> Optional.of(SYMBOL_STATUS_MESSAGE);
            case 65 -> Optional.of(ADD_ORDER_MESSAGE);
            case 70 -> Optional.of(ADD_ATTRIBUTED_ORDER_MESSAGE);
            case 68 -> Optional.of(ORDER_DELETED_MESSAGE);
            case 85 -> Optional.of(ORDER_MODIFIED_MESSAGE);
            case 121 -> Optional.of(ORDER_BOOK_CLEAR_MESSAGE);
            case 69 -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 67 -> Optional.of(ORDER_EXECUTED_WITH_PRICE_SIZE_MESSAGE);
            case 80 -> Optional.of(TRADE_MESSAGE);
            case 81 -> Optional.of(AUCTION_TRADE_MESSAGE);
            case 120 -> Optional.of(OFF_BOOK_TRADE_MESSAGE);
            case 118 -> Optional.of(RECOVERY_TRADE_MESSAGE);
            case 73 -> Optional.of(AUCTION_INFO_MESSAGE);
            case 119 -> Optional.of(STATISTICS_MESSAGE);
            case 128 -> Optional.of(EXTENDED_STATISTICS_MESSAGE);
            case 117 -> Optional.of(NEWS_MESSAGE);
            case 113 -> Optional.of(TOP_OF_BOOK_MESSAGE);
            case 105 -> Optional.of(INDICATIVE_QUOTE_INFO_MESSAGE);
            default -> Optional.empty();
        };
    }
}
