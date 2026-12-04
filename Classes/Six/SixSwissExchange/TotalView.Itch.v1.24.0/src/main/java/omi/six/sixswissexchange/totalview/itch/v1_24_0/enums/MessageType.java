package omi.six.sixswissexchange.totalview.itch.v1_24_0.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Timestamp of seconds since midnight, used in combination with the nanoseconds timestamp of each message
     */
    TIME_STAMP_SECONDS_MESSAGE('T', "Timestamp of seconds since midnight, used in combination with the nanoseconds timestamp of each message"),

    /**
     * Sent as a result of trade events at the system, group and Orderbook level
     */
    SYSTEM_EVENT_MESSAGE('S', "Sent as a result of trade events at the system, group and Orderbook level"),

    /**
     * Shows the Quantity Tick (Category) of a Security
     */
    QUANTITY_TICK_SIZE_MESSAGE('M', "Shows the Quantity Tick (Category) of a Security"),

    /**
     * Shows the Price Tick (Category) of a Security
     */
    PRICE_TICK_SIZE_MESSAGE('L', "Shows the Price Tick (Category) of a Security"),

    /**
     * Provides the basic reference data for the active Orderbooks for a specific OBM partition
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R', "Provides the basic reference data for the active Orderbooks for a specific OBM partition"),

    /**
     * Sent as a result of an Orderbook state or condition change
     */
    ORDERBOOK_TRADING_ACTION_MESSAGE('H', "Sent as a result of an Orderbook state or condition change"),

    /**
     * A new order has been accepted and added to the book; an Order Number and Quantity of zero carries the reference price
     */
    ADD_ORDER_MESSAGE('A', "A new order has been accepted and added to the book; an Order Number and Quantity of zero carries the reference price"),

    /**
     * An order on the book has been executed in whole or in part
     */
    ORDER_EXECUTED_MESSAGE('E', "An order on the book has been executed in whole or in part"),

    /**
     * An order on the book has been executed at a price different from its initial display price
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C', "An order on the book has been executed at a price different from its initial display price"),

    /**
     * Sent prior to the individual order execution and trade messages for an incoming order that executes in the CLOB or QDM order book
     */
    EXECUTION_SUMMARY_MESSAGE('Y', "Sent prior to the individual order execution and trade messages for an incoming order that executes in the CLOB or QDM order book"),

    /**
     * Informs about a trade without pre-trade transparency
     */
    TRADE_MESSAGE('P', "Informs about a trade without pre-trade transparency"),

    /**
     * Informs about a SIX Swiss Exchange mistrade decision
     */
    BROKEN_TRADE_MESSAGE('B', "Informs about a SIX Swiss Exchange mistrade decision"),

    /**
     * Sent whenever an order on the Orderbook is being cancelled
     */
    ORDER_DELETE_MESSAGE('D', "Sent whenever an order on the Orderbook is being cancelled"),

    /**
     * Sent whenever an order on the Orderbook has been cancel-replaced
     */
    ORDER_REPLACE_MESSAGE('U', "Sent whenever an order on the Orderbook has been cancel-replaced"),

    /**
     * Sent during non-automatic matching periods telling the users what would happen if the book was uncrossed now
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I', "Sent during non-automatic matching periods telling the users what would happen if the book was uncrossed now");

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
            case 'T' -> Optional.of(TIME_STAMP_SECONDS_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'M' -> Optional.of(QUANTITY_TICK_SIZE_MESSAGE);
            case 'L' -> Optional.of(PRICE_TICK_SIZE_MESSAGE);
            case 'R' -> Optional.of(ORDERBOOK_DIRECTORY_MESSAGE);
            case 'H' -> Optional.of(ORDERBOOK_TRADING_ACTION_MESSAGE);
            case 'A' -> Optional.of(ADD_ORDER_MESSAGE);
            case 'E' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 'C' -> Optional.of(ORDER_EXECUTED_WITH_PRICE_MESSAGE);
            case 'Y' -> Optional.of(EXECUTION_SUMMARY_MESSAGE);
            case 'P' -> Optional.of(TRADE_MESSAGE);
            case 'B' -> Optional.of(BROKEN_TRADE_MESSAGE);
            case 'D' -> Optional.of(ORDER_DELETE_MESSAGE);
            case 'U' -> Optional.of(ORDER_REPLACE_MESSAGE);
            case 'I' -> Optional.of(INDICATIVE_PRICE_QUANTITY_MESSAGE);
            default -> Optional.empty();
        };
    }
}
