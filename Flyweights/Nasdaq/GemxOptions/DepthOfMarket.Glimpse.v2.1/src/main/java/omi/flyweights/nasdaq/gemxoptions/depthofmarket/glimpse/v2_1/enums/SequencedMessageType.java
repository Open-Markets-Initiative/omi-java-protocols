package omi.flyweights.nasdaq.gemxoptions.depthofmarket.glimpse.v2_1.enums;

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
     * An Add Order Message indicates that a new order has been accepted and was added to the displayable book.
     */
    ADD_ORDER_SHORT_FORM_MESSAGE('r'),

    /**
     * An Add Order Message indicates that a new order has been accepted and was added to the displayable book.
     */
    ADD_ORDER_LONG_FORM_MESSAGE('o'),

    /**
     * An Add Quote Message indicates that a new quote has been accepted and was added to the displayable book.
     */
    ADD_QUOTE_SHORT_FORM_MESSAGE('j'),

    /**
     * An Add Quote Message indicates that a new quote has been accepted and was added to the displayable book.
     */
    ADD_QUOTE_LONG_FORM_MESSAGE('J'),

    /**
     * The Snapshot message reflects the Depth of Market sequence number at the time the GLIMPSE spin was requested.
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
