package omi.nseindia.nseix.mtbtndal.tbt.v1_5.enums;

import java.util.Optional;

/**
 * cMsgType. Code identifying message type [1, Char]
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Beginning of day contract master information, sent before the market opens on Stream Id no. 99, for contracts valid in the NSE IX market.
     */
    CONTRACT_INFORMATION_MESSAGE('c', "Beginning of day contract master information, sent before the market opens on Stream Id no. 99, for contracts valid in the NSE IX market."),

    /**
     * Information about the spread contracts valid in the NSE IX market, sent on Stream Id no. 99.
     */
    SPREAD_CONTRACT_INFORMATION_MESSAGE('d', "Information about the spread contracts valid in the NSE IX market, sent on Stream Id no. 99."),

    /**
     * For every new order request, this message is sent. All new order requests are sent, including the active orders.
     */
    NEW_ORDER_MESSAGE('N', "For every new order request, this message is sent. All new order requests are sent, including the active orders."),

    /**
     * For every order modification request, this message is sent. Modifications must be handled on the basis of Order Id and not on Price; one whose original Order Id is not found should be treated as a New Order.
     */
    ORDER_MODIFICATION_MESSAGE('M', "For every order modification request, this message is sent. Modifications must be handled on the basis of Order Id and not on Price; one whose original Order Id is not found should be treated as a New Order."),

    /**
     * For every order cancellation request, this message is sent. Cancellations must be handled on the basis of Order Id and not on Price; one whose original Order Id is not found should be ignored.
     */
    ORDER_CANCELLATION_MESSAGE('X', "For every order cancellation request, this message is sent. Cancellations must be handled on the basis of Order Id and not on Price; one whose original Order Id is not found should be ignored."),

    /**
     * Sent whenever an order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time.
     */
    TRADE_MESSAGE('T', "Sent whenever an order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time."),

    /**
     * For every new spread order request, this message is sent. All new spread order requests are sent, including the active orders.
     */
    NEW_SPREAD_ORDER_MESSAGE('G', "For every new spread order request, this message is sent. All new spread order requests are sent, including the active orders."),

    /**
     * For every spread order modification request, this message is sent.
     */
    SPREAD_ORDER_MODIFICATION_MESSAGE('H', "For every spread order modification request, this message is sent."),

    /**
     * For every spread order cancellation request, this message is sent.
     */
    SPREAD_ORDER_CANCELLATION_MESSAGE('J', "For every spread order cancellation request, this message is sent."),

    /**
     * Sent whenever a spread order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored.
     */
    SPREAD_TRADE_MESSAGE('K', "Sent whenever a spread order in the order book gets executed fully or partially. Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored."),

    /**
     * Sent whenever the status of the market is changed to pre-open, pre-open end, open, closed, pre-close or pre-close end, for both T and T+1 sessions.
     */
    MARKET_STATUS_MESSAGE('S', "Sent whenever the status of the market is changed to pre-open, pre-open end, open, closed, pre-close or pre-close end, for both T and T+1 sessions."),

    /**
     * Indicative equilibrium price and quantity, sent for contracts with pre-open and pre-close sessions, only between the pre-open or pre-close and the pre-open end or pre-close end statuses, when the indicative price and quantity are determined or updated during order collection.
     */
    INDICATIVE_PRICE_AND_QUANTITY_MESSAGE('P', "Indicative equilibrium price and quantity, sent for contracts with pre-open and pre-close sessions, only between the pre-open or pre-close and the pre-open end or pre-close end statuses, when the indicative price and quantity are determined or updated during order collection."),

    /**
     * End of session market statistics (Bhavcopy), sent on Stream Id no. 99.
     */
    MARKET_STATISTICS_INFORMATION_MESSAGE('f', "End of session market statistics (Bhavcopy), sent on Stream Id no. 99."),

    /**
     * Open interest of the contracts traded, sent during trading hours on Stream Id no. 99.
     */
    OPEN_INTEREST_MESSAGE('o', "Open interest of the contracts traded, sent during trading hours on Stream Id no. 99."),

    /**
     * Sent when there is no data available for a few seconds. The sequence number field in the Stream Header will have the value 0 (zero) for this message.
     */
    HEARTBEAT_MESSAGE('Z', "Sent when there is no data available for a few seconds. The sequence number field in the Stream Header will have the value 0 (zero) for this message.");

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
            case 'c' -> Optional.of(CONTRACT_INFORMATION_MESSAGE);
            case 'd' -> Optional.of(SPREAD_CONTRACT_INFORMATION_MESSAGE);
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
            case 'f' -> Optional.of(MARKET_STATISTICS_INFORMATION_MESSAGE);
            case 'o' -> Optional.of(OPEN_INTEREST_MESSAGE);
            case 'Z' -> Optional.of(HEARTBEAT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
