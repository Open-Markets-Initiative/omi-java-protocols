package omi.flyweights.nseindia.nsecm.mtbtndal.tbt.v6_6.enums;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * For every new order request, this message is sent.
     */
    NEW_ORDER_MESSAGE('N'),

    /**
     * For every order modification request, this message is sent.
     */
    ORDER_MODIFICATION_MESSAGE('M'),

    /**
     * For every order cancellation request, this message is sent.
     */
    ORDER_CANCELLATION_MESSAGE('X'),

    /**
     * Sent whenever an order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    TRADE_MESSAGE('T'),

    /**
     * CD segment only. For every new spread order request, this message is sent.
     */
    NEW_SPREAD_ORDER_MESSAGE('G'),

    /**
     * CD segment only. For every spread order modification request, this message is sent.
     */
    SPREAD_ORDER_MODIFICATION_MESSAGE('H'),

    /**
     * CD segment only. For every spread order cancellation request, this message is sent.
     */
    SPREAD_ORDER_CANCELLATION_MESSAGE('J'),

    /**
     * CD segment only. Sent whenever a spread order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    SPREAD_TRADE_MESSAGE('K'),

    /**
     * CM segment only. Sent whenever a Trade gets cancelled. Both the Order IDs will have value as zero in this message.
     */
    TRADE_CANCEL_MESSAGE('C'),

    /**
     * Sent when there is no data available for a few seconds, on all Streams. The sequence number field in the Stream Header will have the value 0 (zero) for this message.
     */
    HEARTBEAT_MESSAGE('Z');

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
