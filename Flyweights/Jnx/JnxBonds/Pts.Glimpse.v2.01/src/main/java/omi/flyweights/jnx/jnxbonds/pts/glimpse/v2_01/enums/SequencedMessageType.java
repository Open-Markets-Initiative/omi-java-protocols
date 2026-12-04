package omi.flyweights.jnx.jnxbonds.pts.glimpse.v2_01.enums;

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
     * An Order Added Message indicates that a new order has been accepted by the Japannext PTS execution system and has been added to the displayable order book.
     */
    ORDER_ADDED_MESSAGE('A'),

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
