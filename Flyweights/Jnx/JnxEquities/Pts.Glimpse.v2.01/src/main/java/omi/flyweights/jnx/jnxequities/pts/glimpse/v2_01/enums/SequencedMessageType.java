package omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * A Timestamp – Seconds Message is sent for every second in which at least one other message type is sent.
     */
    TIMESTAMP_SECONDS_MESSAGE('T'),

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
     * The End of Snapshot Message provides the next sequence number of the real-time ITCH market data feed at the time the snapshot was taken.
     */
    END_OF_SNAPSHOT_MESSAGE('G');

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
