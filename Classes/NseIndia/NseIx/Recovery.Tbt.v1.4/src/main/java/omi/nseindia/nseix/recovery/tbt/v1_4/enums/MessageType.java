package omi.nseindia.nseix.recovery.tbt.v1_4.enums;

import java.util.Optional;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent for every new order request, including the active orders (section 6.1).
     */
    NEW_ORDER_MESSAGE('N', "Sent for every new order request, including the active orders (section 6.1)."),

    /**
     * Sent for every order modification request (section 6.1). When the original Order Id is not found, the message is treated as a new order.
     */
    ORDER_MODIFICATION_MESSAGE('M', "Sent for every order modification request (section 6.1). When the original Order Id is not found, the message is treated as a new order."),

    /**
     * Sent for every order cancellation request (section 6.1). When the original Order Id is not found, the message is ignored.
     */
    ORDER_CANCELLATION_MESSAGE('X', "Sent for every order cancellation request (section 6.1). When the original Order Id is not found, the message is ignored."),

    /**
     * Sent whenever an order in the order book gets executed fully or partially (section 6.2). Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time.
     */
    TRADE_MESSAGE('T', "Sent whenever an order in the order book gets executed fully or partially (section 6.2). Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time."),

    /**
     * Sent for every new spread order request, including the active orders (section 6.3).
     */
    NEW_SPREAD_ORDER_MESSAGE('G', "Sent for every new spread order request, including the active orders (section 6.3)."),

    /**
     * Sent for every spread order modification request (section 6.3).
     */
    SPREAD_ORDER_MODIFICATION_MESSAGE('H', "Sent for every spread order modification request (section 6.3)."),

    /**
     * Sent for every spread order cancellation request (section 6.3).
     */
    SPREAD_ORDER_CANCELLATION_MESSAGE('J', "Sent for every spread order cancellation request (section 6.3)."),

    /**
     * Sent whenever a spread order in the order book gets executed fully or partially (section 6.4). Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    SPREAD_TRADE_MESSAGE('K', "Sent whenever a spread order in the order book gets executed fully or partially (section 6.4). Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored."),

    /**
     * Sent whenever the status of the market is changed to preopen, preopen-end, open, closed, preclose and preclose-end, for both T and T+1 sessions (section 6.5).
     */
    MARKET_STATUS_MESSAGE('S', "Sent whenever the status of the market is changed to preopen, preopen-end, open, closed, preclose and preclose-end, for both T and T+1 sessions (section 6.5)."),

    /**
     * Indicative equilibrium price and quantity, sent for contracts with pre-open and pre-close sessions, only between the preopen or preclose and the preopen end or preclose end statuses, when the indicative price and quantity are determined or updated during order collection (section 6.6).
     */
    INDICATIVE_PRICE_AND_QUANTITY_MESSAGE('P', "Indicative equilibrium price and quantity, sent for contracts with pre-open and pre-close sessions, only between the preopen or preclose and the preopen end or preclose end statuses, when the indicative price and quantity are determined or updated during order collection (section 6.6)."),

    /**
     * Sent when there is no data available for a few seconds; the sequence number field in the Stream Header will have the value 0 (zero) (section 9).
     */
    HEARTBEAT_MESSAGE('Z', "Sent when there is no data available for a few seconds; the sequence number field in the Stream Header will have the value 0 (zero) (section 9)."),

    /**
     * First message sent by the Recovery Server, indicating whether the request was processed successfully; the Stream Header's sequence number is zero.
     */
    TICK_DATA_RECOVERY_RESPONSE_MESSAGE('Y', "First message sent by the Recovery Server, indicating whether the request was processed successfully; the Stream Header's sequence number is zero.");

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
            case 'S' -> Optional.of(MARKET_STATUS_MESSAGE);
            case 'P' -> Optional.of(INDICATIVE_PRICE_AND_QUANTITY_MESSAGE);
            case 'Z' -> Optional.of(HEARTBEAT_MESSAGE);
            case 'Y' -> Optional.of(TICK_DATA_RECOVERY_RESPONSE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
