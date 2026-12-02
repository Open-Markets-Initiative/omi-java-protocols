package omi.flyweights.biva.bivaequities.basic.itch.v1_12.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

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
     * Trade message
     */
    TRADE_MESSAGE('P'),

    /**
     * Best bid offer quotation message
     */
    BEST_BID_OFFER_MESSAGE('Q'),

    /**
     * Orderbook reference price message
     */
    ORDERBOOK_REFERENCE_PRICE_MESSAGE('X');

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
