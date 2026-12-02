package omi.flyweights.odx.odxequities.pts.itch.v1_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Reflects the number of seconds past midnight
     */
    SECONDS_MESSAGE('T'),

    /**
     * System Event Messages signal data feed, system and market events
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * The Price Tick Size Message is used to communicate tick size information for a given price range
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * The Orderbook Directory Message is used to disseminate orderbook information for all active orderbooks
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * The Trading State Message is used to indicate the current trading state of an orderbook
     */
    TRADING_STATE_MESSAGE('H'),

    /**
     * The Short Selling Price Restriction State Message is used to indicate the current short selling price restriction state of an orderbook
     */
    SHORT_SELLING_PRICE_RESTRICTION_STATE_MESSAGE('Y'),

    /**
     * An Order Added Message is generated each time a new order is accepted by the ODX PTS execution system
     */
    ORDER_ADDED_MESSAGE('A'),

    /**
     * An Order Added with Attributes Message is generated for orders with market specific attributes accepted by the ODX PTS execution system
     */
    ORDER_ADDED_WITH_ATTRIBUTES_MESSAGE('F'),

    /**
     * An Order Executed Message is sent whenever an order on the book is executed in whole or in part
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * An Order Deleted Message is sent whenever an order on the book is cancelled
     */
    ORDER_DELETED_MESSAGE('D'),

    /**
     * An Order Replaced Message is sent whenever an order on the book is replaced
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
