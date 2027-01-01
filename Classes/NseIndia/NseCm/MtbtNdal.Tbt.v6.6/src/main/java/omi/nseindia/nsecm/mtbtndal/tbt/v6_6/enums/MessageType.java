package omi.nseindia.nsecm.mtbtndal.tbt.v6_6.enums;

import java.util.Optional;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * For every new order request, this message is sent.
     */
    NEW_ORDER_MESSAGE('N', "For every new order request, this message is sent."),

    /**
     * For every order modification request, this message is sent.
     */
    ORDER_MODIFICATION_MESSAGE('M', "For every order modification request, this message is sent."),

    /**
     * For every order cancellation request, this message is sent.
     */
    ORDER_CANCELLATION_MESSAGE('X', "For every order cancellation request, this message is sent."),

    /**
     * Sent whenever an order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    TRADE_MESSAGE('T', "Sent whenever an order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored."),

    /**
     * CD segment only. For every new spread order request, this message is sent.
     */
    NEW_SPREAD_ORDER_MESSAGE('G', "CD segment only. For every new spread order request, this message is sent."),

    /**
     * CD segment only. For every spread order modification request, this message is sent.
     */
    SPREAD_ORDER_MODIFICATION_MESSAGE('H', "CD segment only. For every spread order modification request, this message is sent."),

    /**
     * CD segment only. For every spread order cancellation request, this message is sent.
     */
    SPREAD_ORDER_CANCELLATION_MESSAGE('J', "CD segment only. For every spread order cancellation request, this message is sent."),

    /**
     * CD segment only. Sent whenever a spread order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    SPREAD_TRADE_MESSAGE('K', "CD segment only. Sent whenever a spread order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored."),

    /**
     * CM segment only. Sent whenever a Trade gets cancelled. Both the Order IDs will have value as zero in this message.
     */
    TRADE_CANCEL_MESSAGE('C', "CM segment only. Sent whenever a Trade gets cancelled. Both the Order IDs will have value as zero in this message."),

    /**
     * Sent when there is no data available for a few seconds, on all Streams. The sequence number field in the Stream Header will have the value 0 (zero) for this message.
     */
    HEARTBEAT_MESSAGE('Z', "Sent when there is no data available for a few seconds, on all Streams. The sequence number field in the Stream Header will have the value 0 (zero) for this message.");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'N' -> Optional.of(NEW_ORDER_MESSAGE);
            case 'M' -> Optional.of(ORDER_MODIFICATION_MESSAGE);
            case 'X' -> Optional.of(ORDER_CANCELLATION_MESSAGE);
            case 'T' -> Optional.of(TRADE_MESSAGE);
            case 'G' -> Optional.of(NEW_SPREAD_ORDER_MESSAGE);
            case 'H' -> Optional.of(SPREAD_ORDER_MODIFICATION_MESSAGE);
            case 'J' -> Optional.of(SPREAD_ORDER_CANCELLATION_MESSAGE);
            case 'K' -> Optional.of(SPREAD_TRADE_MESSAGE);
            case 'C' -> Optional.of(TRADE_CANCEL_MESSAGE);
            case 'Z' -> Optional.of(HEARTBEAT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
