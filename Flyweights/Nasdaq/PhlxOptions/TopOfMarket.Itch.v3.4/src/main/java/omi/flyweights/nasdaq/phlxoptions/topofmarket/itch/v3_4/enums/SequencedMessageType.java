package omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_4.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    TIMESTAMP_MESSAGE('T'),

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * At the start of each trading day, the options system disseminates directory messages for all symbols eligible for the auction process in the options system.
     */
    OPTIONS_DIRECTORY_MESSAGE('D'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * The options system uses this administrative message to indicate when an option has completed the opening process and is now available for auto execution or when the option has closed and is no longer available for auto execution.
     */
    SECURITY_OPEN_CLOSED_MESSAGE('O'),

    /**
     * Whenever the best bid and ask position changes on both sides, the options system will send its best bid and ask update via the data feed for the affected security.
     */
    SHORT_BEST_BID_AND_ASK_UPDATE_MESSAGE('q'),

    /**
     * This message is the same as the Best Bid AND Ask Update Message – Short Form described above except that Prices and Sizes are 4 byte Integers, the prices having 4 implied decimal places.
     */
    LONG_BEST_BID_AND_ASK_UPDATE_MESSAGE('Q'),

    /**
     * The options system will continuously calculate its best bid and offer position for active options contracts on the options market during the trading day. Whenever the best bid or ask position changes on one side but not the other side, the options system will send its best bid or ask update via this feed for the affected security.
     */
    SHORT_BEST_ASK_UPDATE_MESSAGE('a'),

    /**
     * The options system will continuously calculate its best bid and offer position for active options contracts on the options market during the trading day. Whenever the best bid or ask position changes on one side but not the other side, the options system will send its best bid or ask update via this feed for the affected security.
     */
    SHORT_BEST_BID_UPDATE_MESSAGE('b'),

    /**
     * This message is the same as the Best Bid OR Ask Update Message – Short Form described above except that Prices and Sizes are 4 byte Integers, the price having 4 implied decimal places.
     */
    LONG_BEST_ASK_UPDATE_MESSAGE('A'),

    /**
     * This message is the same as the Best Bid OR Ask Update Message – Short Form described above except that Prices and Sizes are 4 byte Integers, the price having 4 implied decimal places.
     */
    LONG_BEST_BID_UPDATE_MESSAGE('B'),

    /**
     * The Trade Report message will be used to relay execution system transactions that are reported during the current business day. The options system only reports one-side of a trade execution on the feed and other data feed products.
     */
    TRADE_REPORT_MESSAGE('R'),

    /**
     * The following message is used in the event that an options trade transaction is broken on the same business day that it is reported.
     */
    BROKEN_TRADE_REPORT_MESSAGE('X'),

    /**
     * The End of replay Sequence message reflects the sequence number at the time replay of existing messages is complete. The firms can then use this sequence number to resume on the real time Mold channel. Only for SoupBINTCP.
     */
    END_OF_REPLAY_SEQUENCE_MESSAGE('M');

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
