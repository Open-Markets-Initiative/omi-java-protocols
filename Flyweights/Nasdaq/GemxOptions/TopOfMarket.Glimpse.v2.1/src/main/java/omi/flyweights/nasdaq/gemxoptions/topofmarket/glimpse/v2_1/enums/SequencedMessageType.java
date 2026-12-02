package omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.enums;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Derivative Directory Message for active options symbols.
     */
    DERIVATIVE_DIRECTORY_MESSAGE('m'),

    /**
     * The options system uses this administrative message to indicate the current trading status of an index or equity option within the options market.
     */
    TRADING_ACTION_MESSAGE('H'),

    /**
     * Best Bid AND Ask Update message with 2 byte Price and Size fields.
     */
    BEST_BID_AND_ASK_UPDATE_SHORT_FORM_MESSAGE('q'),

    /**
     * Best Bid AND Ask Update message with 4 byte Price and Size fields.
     */
    BEST_BID_AND_ASK_UPDATE_LONG_FORM_MESSAGE('Q'),

    /**
     * Best Bid OR Ask Update message with 2 byte Price and Size fields, bid side.
     */
    BEST_BID_OR_ASK_UPDATE_SHORT_FORM_MESSAGE_B('b'),

    /**
     * Best Bid OR Ask Update message with 2 byte Price and Size fields, ask side.
     */
    BEST_BID_OR_ASK_UPDATE_SHORT_FORM_MESSAGE_A('a'),

    /**
     * Best Bid OR Ask Update message with 4 byte Price and Size fields, bid side.
     */
    BEST_BID_OR_ASK_UPDATE_LONG_FORM_MESSAGE_B('B'),

    /**
     * Best Bid OR Ask Update message with 4 byte Price and Size fields, ask side.
     */
    BEST_BID_OR_ASK_UPDATE_LONG_FORM_MESSAGE_A('A'),

    /**
     * The Snapshot message reflects the Top of Market sequence number at the time the GLIMPSE spin was requested.
     */
    SNAPSHOT_MESSAGE('M');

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
