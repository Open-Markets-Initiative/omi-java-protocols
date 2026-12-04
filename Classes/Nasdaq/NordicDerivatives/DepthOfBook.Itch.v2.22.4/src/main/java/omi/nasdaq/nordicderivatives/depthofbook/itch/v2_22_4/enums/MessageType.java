package omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message is sent every second for which at least one ITCH message is being generated. The message contains the number of seconds since the start of 1970-01-01 00:00:00 UTC, also called Unix Time
     */
    SECONDS_MESSAGE('T', "This message is sent every second for which at least one ITCH message is being generated. The message contains the number of seconds since the start of 1970-01-01 00:00:00 UTC, also called Unix Time"),

    /**
     * At the start of each trading day, Order book directory messages are disseminated for all active securities, including halted securities, in the Genium INET Trading system. Intra-day transmissions of this message may occur when new order books are added to the system; updates to existing order books may also be represented by intra-day Order book Directory messages
     */
    ORDER_BOOK_DIRECTORY('R', "At the start of each trading day, Order book directory messages are disseminated for all active securities, including halted securities, in the Genium INET Trading system. Intra-day transmissions of this message may occur when new order books are added to the system; updates to existing order books may also be represented by intra-day Order book Directory messages"),

    /**
     * Specialized directory message used when Combination order books are traded in the marketplace. It represents both standard combinations defined by the exchange and tailor-made combinations created by members. Intra-day transmissions may occur when new combination order books are added, typically for tailor-made combinations
     */
    COMBINATION_ORDER_BOOK_DIRECTORY('M', "Specialized directory message used when Combination order books are traded in the marketplace. It represents both standard combinations defined by the exchange and tailor-made combinations created by members. Intra-day transmissions may occur when new combination order books are added, typically for tailor-made combinations"),

    /**
     * Contains information on a tick size for a price range. Together, all Tick Size messages with the same order book ID form a complete Tick Size Table. The number of decimals in prices are given by the Order Book Directory message for this order book
     */
    TICK_SIZE_TABLE_ENTRY('L', "Contains information on a tick size for a price range. Together, all Tick Size messages with the same order book ID form a complete Tick Size Table. The number of decimals in prices are given by the Order Book Directory message for this order book"),

    /**
     * The system event message type is used to signal a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S', "The system event message type is used to signal a market or data feed handler event"),

    /**
     * The Order book state message relays information on state changes
     */
    ORDER_BOOK_STATE_MESSAGE('O', "The Order book state message relays information on state changes"),

    /**
     * The Stressed Market Message is sent whenever the Stressed Market state has changed
     */
    STRESSED_MARKET_MESSAGE('K', "The Stressed Market Message is sent whenever the Stressed Market state has changed"),

    /**
     * The Exceptional Market Message is sent whenever the Exceptional Market state has changed
     */
    EXCEPTIONAL_MARKET_MESSAGE('X', "The Exceptional Market Message is sent whenever the Exceptional Market state has changed"),

    /**
     * Add Order Message. Indicates that a new order has been accepted by the Genium INET Trading system and was added to the displayable book. Generated for unattributed orders
     */
    ADD_ORDER_NO_MPID_ATTRIBUTION('A', "Add Order Message. Indicates that a new order has been accepted by the Genium INET Trading system and was added to the displayable book. Generated for unattributed orders"),

    /**
     * Add Order Message. Indicates that a new order has been accepted by the Genium INET Trading system and was added to the displayable book. Generated for attributed orders and quotations
     */
    ADD_ORDER_WITH_MPID_ATTRIBUTION('F', "Add Order Message. Indicates that a new order has been accepted by the Genium INET Trading system and was added to the displayable book. Generated for attributed orders and quotations"),

    /**
     * Sent whenever an order on the book is executed in whole or in part. Multiple Order Executed Messages on the same order are cumulative
     */
    ORDER_EXECUTED_MESSAGE('E', "Sent whenever an order on the book is executed in whole or in part. Multiple Order Executed Messages on the same order are cumulative"),

    /**
     * Sent in the relatively rare event that an order on the book is executed in whole or in part with a price different than the initial display price. Combination orders on the book that execute are always represented by this message, with the Printable flag set to N
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C', "Sent in the relatively rare event that an order on the book is executed in whole or in part with a price different than the initial display price. Combination orders on the book that execute are always represented by this message, with the Printable flag set to N"),

    /**
     * Sent whenever an existing order on the book has been modified through an alter action. The Side, Order book ID and attribution (if any) remain the same as the original order. NOTE: The Order Replace Message is not used, it remains in the ITCH specification for future reference
     */
    ORDER_REPLACE_MESSAGE('U', "Sent whenever an existing order on the book has been modified through an alter action. The Side, Order book ID and attribution (if any) remain the same as the original order. NOTE: The Order Replace Message is not used, it remains in the ITCH specification for future reference"),

    /**
     * Sent whenever an order on the book is being deleted. Order Deletes are also sent when an order with an undisclosed quantity is fully filled, when orders are suspended due to connection loss, and for all existing orders prior to an auction where market by order dissemination is disabled
     */
    ORDER_DELETE_MESSAGE('D', "Sent whenever an order on the book is being deleted. Order Deletes are also sent when an order with an undisclosed quantity is fully filled, when orders are suspended due to connection loss, and for all existing orders prior to an auction where market by order dissemination is disabled"),

    /**
     * Provides execution details for normal match events involving non-displayable order types, and is also used to publish individual cross trades
     */
    TRADE_MESSAGE('P', "Provides execution details for normal match events involving non-displayable order types, and is also used to publish individual cross trades"),

    /**
     * Used when auctions occur. The message provides the changes in equilibrium price. If any Price field has bit 31 set (the highest bit, MIN_INT) while all other bits are zero (decimal -2147483648), this means that no price is available
     */
    EQUILIBRIUM_PRICE_UPDATE('Z', "Used when auctions occur. The message provides the changes in equilibrium price. If any Price field has bit 31 set (the highest bit, MIN_INT) while all other bits are zero (decimal -2147483648), this means that no price is available"),

    /**
     * Used to publish Quote Requests from clients
     */
    QUOTE_REQUEST_MESSAGE('q', "Used to publish Quote Requests from clients");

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
            case 'T' -> Optional.of(SECONDS_MESSAGE);
            case 'R' -> Optional.of(ORDER_BOOK_DIRECTORY);
            case 'M' -> Optional.of(COMBINATION_ORDER_BOOK_DIRECTORY);
            case 'L' -> Optional.of(TICK_SIZE_TABLE_ENTRY);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'O' -> Optional.of(ORDER_BOOK_STATE_MESSAGE);
            case 'K' -> Optional.of(STRESSED_MARKET_MESSAGE);
            case 'X' -> Optional.of(EXCEPTIONAL_MARKET_MESSAGE);
            case 'A' -> Optional.of(ADD_ORDER_NO_MPID_ATTRIBUTION);
            case 'F' -> Optional.of(ADD_ORDER_WITH_MPID_ATTRIBUTION);
            case 'E' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 'C' -> Optional.of(ORDER_EXECUTED_WITH_PRICE_MESSAGE);
            case 'U' -> Optional.of(ORDER_REPLACE_MESSAGE);
            case 'D' -> Optional.of(ORDER_DELETE_MESSAGE);
            case 'P' -> Optional.of(TRADE_MESSAGE);
            case 'Z' -> Optional.of(EQUILIBRIUM_PRICE_UPDATE);
            case 'q' -> Optional.of(QUOTE_REQUEST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
