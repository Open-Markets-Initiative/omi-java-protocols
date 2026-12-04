package omi.flyweights.jnx.jnxequities.pts.itch.v2_02.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * A Timestamp – Seconds Message is sent for every second in which at least one other message type is sent.
     */
    SECONDS_MESSAGE('T'),

    /**
     * System Event Messages denote data feed, system, and market events.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Price Tick Size Messages define a set of price tick size tables.
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * Orderbook Directory Messages provide information about order books available in the Japannext PTS execution system.
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * A Trading State Message indicates the current trading state of an order book.
     */
    TRADING_STATE_MESSAGE('H'),

    /**
     * A Short Selling Price Restriction State Message indicates the current short selling price restriction state of an order book.
     */
    SHORT_SELLING_PRICE_RESTRICTION_STATE_MESSAGE('Y'),

    /**
     * An Order Added Message is generated for normal orders accepted by the system.
     */
    ORDER_ADDED_MESSAGE_NO_ATTRIBUTES('A'),

    /**
     * An Order Added with Attributes Message is generated for orders with market-specific attributes accepted by the system.
     */
    ORDER_ADDED_WITH_ATTRIBUTES_MESSAGE('F'),

    /**
     * An Order Executed Message is sent whenever an order in the order book is fully or partially executed.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * An Order Deleted Message is sent whenever an order in the order book has been canceled.
     */
    ORDER_DELETED_MESSAGE('D'),

    /**
     * An Order Replaced Message is sent whenever an order in the order book has been replaced.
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
