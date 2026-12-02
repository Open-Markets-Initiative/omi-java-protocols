package omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, Nasdaq disseminates options symbol directory messages for all active options symbols in the system.
     */
    DERIVATIVE_DIRECTORY_MESSAGE('m'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * The options system will continuously calculate its best bid and offer position for active options contracts on the options market during the trading day.
     */
    BEST_BID_AND_ASK_UPDATE_SHORT_FORM_MESSAGE('q'),

    /**
     * This message is the same as the Best Bid AND Ask Update Message - Short Form described above except that Prices and Sizes are 4 byte Integers, the price having 4 implied decimal places.
     */
    BEST_BID_AND_ASK_UPDATE_LONG_FORM_MESSAGE('Q'),

    /**
     * The options system will continuously calculate its best bid and offer position for active options contracts on the options market during the trading day. Whenever the best bid or ask position changes on one side but not the other side, the options system will send its best bid or ask update via this data feed for the affected security.
     */
    BEST_BID_UPDATE_SHORT_FORM_MESSAGE('b'),

    /**
     * The options system will continuously calculate its best bid and offer position for active options contracts on the options market during the trading day. Whenever the best bid or ask position changes on one side but not the other side, the options system will send its best bid or ask update via this data feed for the affected security.
     */
    BEST_ASK_UPDATE_SHORT_FORM_MESSAGE('a'),

    /**
     * This message is the same as the Best Bid OR Ask Update Message - Short Form described above except that Prices and Sizes are 4 byte Integers, the price having 4 implied decimal places.
     */
    BEST_BID_UPDATE_LONG_FORM_MESSAGE('B'),

    /**
     * This message is the same as the Best Bid OR Ask Update Message - Short Form described above except that Prices and Sizes are 4 byte Integers, the price having 4 implied decimal places.
     */
    BEST_ASK_UPDATE_LONG_FORM_MESSAGE('A');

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
