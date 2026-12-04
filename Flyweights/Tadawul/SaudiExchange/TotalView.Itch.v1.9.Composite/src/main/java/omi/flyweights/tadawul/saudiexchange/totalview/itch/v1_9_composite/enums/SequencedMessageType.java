package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Number of seconds since midnight of the start of the trading day.
     */
    TIMESTAMP_SECONDS_MESSAGE('T'),

    /**
     * Trading system event has been triggered.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Price tick table for one or more Orderbooks.
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * Quantity tick table for one or more Orderbooks.
     */
    QUANTITY_TICK_SIZE_MESSAGE('M'),

    /**
     * Reference data for an Orderbook.
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Suspension/unsuspension of an Orderbook.
     */
    ORDERBOOK_TRADING_ACTION_MESSAGE('H'),

    /**
     * An order has been added to the book.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * An order in the book has been traded at its resting Price.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * An order in the book has been traded at the specified Price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * A quantity not published in the book has been traded.
     */
    TRADE_MESSAGE('P'),

    /**
     * An order in the book has been removed.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * An order in the book has been updated.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Theoretical Opening Price has changed for a book.
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I'),

    /**
     * A reference/close/settlement price has changed for a book.
     */
    ORDERBOOK_PRICE_MESSAGE('X'),

    /**
     * Provides a member of an Index.
     */
    INDEX_MEMBER_DIRECTORY_MESSAGE('Y'),

    /**
     * The value of an Index has been updated.
     */
    INDEX_VALUE_MESSAGE('Z'),

    /**
     * The top-of-book has changed for an Orderbook.
     */
    BEST_BID_OFFER_MESSAGE('Q'),

    /**
     * A News item has been published by the exchange.
     */
    NEWS_MESSAGE('N');

    private static final SequencedMessageType[] BY_WIRE = new SequencedMessageType[256];

    static {
        for (SequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SequencedMessageType(char wire) {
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
    public static SequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
