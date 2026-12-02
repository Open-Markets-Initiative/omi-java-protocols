package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Itch timestamp, number of seconds since midnight of the system start
     */
    TIME_STAMP_SECONDS_MESSAGE('T'),

    /**
     * System event message
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Orderbook price tick table
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * Orderbook quantity tick table
     */
    QUANTITY_TICK_SIZE_MESSAGE('M'),

    /**
     * Orderbook directory
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Participant directory
     */
    PARTICIPANT_DIRECTORY_MESSAGE('F'),

    /**
     * Trading action message
     */
    ORDERBOOK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Orderbook reference price message
     */
    ORDERBOOK_REFERENCE_PRICE_MESSAGE('X'),

    /**
     * Add order message
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Indicative price quantity message
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I'),

    /**
     * Glimpse snapshot message
     */
    GLIMPSE_SNAPSHOT_MESSAGE('G');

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
