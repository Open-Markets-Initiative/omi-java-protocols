package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums;

/**
 * Message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Anchors the feed clock. Every following message states its own time as nanoseconds elapsed since this message.
     */
    TIME_MESSAGE('T'),

    /**
     * Signals a market or data feed handler event, either for the system as a whole or for one symbol group.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Static properties of a symbol. Sent for every symbol in the morning, and again during the day if a symbol changes.
     */
    SYMBOL_DIRECTORY_MESSAGE('R'),

    /**
     * Values and rules for a symbol that can be updated intra-day. Sent for every symbol in the morning, and again during the day if a symbol changes.
     */
    SYMBOL_DYNAMICS_MESSAGE('O'),

    /**
     * Current trading state for a symbol. A symbol suspended intra-day with "V" is unsuspended with "N".
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * A new order added to the displayed book.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * An order on the book executed in whole or in part at the price it was displayed at.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * An order on the book executed in whole or in part at a price other than the one it was displayed at.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * A trade that does not change the displayed book, carrying the full attribution and classification of the execution.
     */
    TRADE_MESSAGE('P'),

    /**
     * A previously transmitted execution that has been broken, naming the match number it cancels.
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * An order cancelled and removed from the displayed book.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * An order on the book replaced with a new quantity and price, keeping its order number.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * The theoretical opening price and matchable quantity for a symbol during an auction.
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I'),

    /**
     * The best bid and offer for a symbol with the quantity at each. During an auction with an indicative price set, the indicative price overwrites both sides.
     */
    BEST_BID_OFFER_MESSAGE('Q'),

    /**
     * The closing price for a symbol.
     */
    CLOSING_PRICE_MESSAGE('F'),

    /**
     * Free text bulletin from the exchange.
     */
    GENERAL_MESSAGE('G'),

    /**
     * The market-on-close imbalance for a symbol, disseminated at regular intervals from the beginning of the MOC Imbalance state until 10 seconds before the close.
     */
    MOC_IMBALANCE_NOTIFICATION_MESSAGE('M'),

    /**
     * The market-on-close imbalance during an Extended Offset Period, which affects only symbols in a Closing Delayed state. Transmitted once, after the MOC closing price calculation is complete.
     */
    EOP_MOC_IMBALANCE_MESSAGE('L'),

    /**
     * The first message a client sends once a Tcp connection to the Retransmission or Spin server is established.
     */
    LOGIN_REQUEST_MESSAGE('l'),

    /**
     * Reply to a Login Request. Always "Y": an invalid user id or password is signalled by the exchange closing the socket after 5 seconds without a response.
     */
    LOGIN_RESPONSE_MESSAGE('a'),

    /**
     * Asks the exchange to replay a range of sequenced messages the client missed.
     */
    RETRANSMISSION_REQUEST_MESSAGE('r'),

    /**
     * States whether the requested retransmission will follow. The replayed messages are framed exactly as the multicast feed sent them.
     */
    RETRANSMISSION_RESPONSE_MESSAGE('b'),

    /**
     * Asks for a snapshot of the whole order book, used by a client that has lost its book rather than detected a gap.
     */
    SPIN_REQUEST_MESSAGE('s'),

    /**
     * Brackets a book snapshot. The exchange acknowledges the spin request with "S", retransmits the book over the same socket, then sends a second response with "E" to mark the end.
     */
    SPIN_RESPONSE_MESSAGE('c'),

    /**
     * Sent by the exchange once per defined period for line integrity testing. The client must send the same message back on receipt, and two consecutive missed heartbeats terminate the connection.
     */
    HEARTBEAT_MESSAGE('h');

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MessageType(char wire) {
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
    public static MessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
