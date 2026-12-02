package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * This message is sent to provide the time since Epoch. It should be used in combination with the Timestamp field of individual messages to determine the exact time for each message.
     */
    TIMESTAMP_MESSAGE('T'),

    /**
     * This message will be sent to provide information about events that are scheduled or triggered by the system. Events may occur at Orderbook, Board, Board+Product or System level.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * This message provides the price ticks (steps) for the orderbooks in the system. It should be used as a lookup from Orderbook Directory [R] messages.
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * This message provides the quantity ticks (steps) for the orderbooks in the system. It should be used as a lookup from Orderbook Directory [R] messages.
     */
    QUANTITY_TICK_SIZE_MESSAGE('M'),

    /**
     * Orderbook Directory Messages are transmitted during the reference data spin. Static data messages are sent at the beginning of the feed and contain exchange reference information.
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * This message indicates the current trading state of an orderbook.
     */
    ORDERBOOK_TRADING_ACTION_MESSAGE('H'),

    /**
     * This message provides dynamic reference values for an orderbook.
     */
    ORDERBOOK_ATTRIBUTE_MESSAGE('X'),

    /**
     * This message provides reference information about system participants.
     */
    FIRM_DIRECTORY_MESSAGE('F'),

    /**
     * This message is sent when an order is added to the orderbook.
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * This message is sent when an order on the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent when an order on the book is executed in whole or in part at a negotiated price different from the order price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent when a trade is cancelled.
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * This message indicates when an order has been removed from the orderbook.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * This message indicates when an order in the orderbook has been modified.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * This message provides auction information including the theoretical opening price and quantity.
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I'),

    /**
     * This message is sent to provide information about off-book matching.
     */
    TRADE_MESSAGE('P'),

    /**
     * This message disseminates exchange news.
     */
    NEWS_MESSAGE('N'),

    /**
     * This message provides details about index members and their respective weightings within an index.
     */
    INDEX_MEMBER_DIRECTORY_MESSAGE('Y'),

    /**
     * This message disseminates index values to market participants.
     */
    INDEX_VALUE_MESSAGE('Z');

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
