package omi.flyweights.odx.odxequities.pts.glimpse.v2_0.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Reflects the number of seconds past midnight
     */
    TIMESTAMP_SECONDS_MESSAGE('T'),

    /**
     * System Event Messages signal data feed, system and market events
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Price Tick Size Messages define a set of price tick size tables
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * Orderbook Directory Messages provide information about orderbooks available in the ODX PTS execution system
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * A Trading State Message indicates the current trading status of an orderbook
     */
    TRADING_STATE_MESSAGE('H'),

    /**
     * A Short Selling Price Restriction State Message indicates the current short selling price restriction status of an orderbook
     */
    SHORT_SELLING_PRICE_RESTRICTION_STATE_MESSAGE('Y'),

    /**
     * An Order Added Message indicates that an order exists in the ODX PTS execution system displayable book
     */
    ORDER_ADDED_MESSAGE('A'),

    /**
     * An Order Added with Attributes Message is generated for orders with market specific attributes present in the system
     */
    ORDER_ADDED_WITH_ATTRIBUTES_MESSAGE('F'),

    /**
     * The End of Snapshot Message provides the next sequence number of the real-time Itch market data feed at the time the snapshot was taken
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
