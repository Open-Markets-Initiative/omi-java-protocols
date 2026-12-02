package omi.flyweights.jnx.jnxequities.pts.glimpse.v1_3.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Reflects the number of seconds past midnight that the Timestamp message was generated.
     */
    TIMESTAMP_SECONDS_MESSAGE('T'),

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
     * Trading State Message indicates the current trading state of an orderbook.
     */
    TRADING_STATE_MESSAGE('H'),

    /**
     * Short Selling Price Restriction State Message indicates the current short selling price restriction state of an orderbook.
     */
    SHORT_SELLING_PRICE_RESTRICTION_STATE_MESSAGE('Y'),

    /**
     * Order Added Message will be generated for normal orders accepted by the system.
     */
    ORDER_ADDED_WITHOUT_ATTRIBUTES_MESSAGE('A'),

    /**
     * Order Added with Attributes Message will be generated for orders with market specific attributes accepted by the system.
     */
    ORDER_ADDED_WITH_ATTRIBUTES_MESSAGE('F'),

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
