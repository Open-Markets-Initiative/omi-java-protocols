package omi.flyweights.jnx.jnxbonds.pts.itch.v1_2.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Number of seconds past midnight that the message was generated; the nanoseconds portion is provided in subsequent messages as the number of nanoseconds since the most recent Timestamp Seconds Message.
     */
    SECONDS_MESSAGE('T'),

    /**
     * System Event Messages signal data feed, system and market events.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Price Tick Size Messages define a set of price tick size tables.
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * Orderbook Directory Messages provide information about orderbooks available in the Japannext PTS execution system.
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Trading State Message indicates current trading status of an orderbook.
     */
    TRADING_STATE_MESSAGE('H'),

    /**
     * Order Added Message indicates that a new order has been accepted by the Japannext PTS execution system and was added to the displayable book.
     */
    ORDER_ADDED_MESSAGE('A'),

    /**
     * Order Executed Message is sent whenever an order in the book is executed in whole or part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Order Deleted Message is sent whenever an order in the book has been canceled.
     */
    ORDER_DELETED_MESSAGE('D'),

    /**
     * Order Replaced Message is sent whenever an order in the book has been replaced.
     */
    ORDER_REPLACED_MESSAGE('U');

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
