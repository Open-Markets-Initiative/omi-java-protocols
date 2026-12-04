package omi.asx.asxsecurities.trade.itch.v3_4.enums;

import java.util.Optional;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message is sent every second for which at least one ASX ITCH message is being generated. The message contains the number of seconds since the start of 1970-01-01 00:00:00 UTC, also called Unix Time.
     */
    SECONDS_MESSAGE('T', "This message is sent every second for which at least one ASX ITCH message is being generated. The message contains the number of seconds since the start of 1970-01-01 00:00:00 UTC, also called Unix Time."),

    /**
     * At the start of each trading day, Order Book Directory messages are disseminated for all active instruments.
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R', "At the start of each trading day, Order Book Directory messages are disseminated for all active instruments."),

    /**
     * The Combination Order Book Directory is a specialised directory message used for combinations. It represents both standard combinations defined by ASX, and tailor-made combinations created by customers.
     */
    COMBINATION_ORDER_BOOK_DIRECTORY_MESSAGE('M', "The Combination Order Book Directory is a specialised directory message used for combinations. It represents both standard combinations defined by ASX, and tailor-made combinations created by customers."),

    /**
     * This message contains information on a tick size for a price range. Together, all Tick Size messages with the same Order Book ID form a complete Tick Size Table. Each order book has a set of Tick Size Table Entries to define its tick size table.
     */
    TICK_SIZE_TABLE_ENTRY_MESSAGE('L', "This message contains information on a tick size for a price range. Together, all Tick Size messages with the same Order Book ID form a complete Tick Size Table. Each order book has a set of Tick Size Table Entries to define its tick size table."),

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S', "The system event message type is used to signal a market or data feed handler event."),

    /**
     * The Order Book State message relays information on session state changes.
     */
    ORDER_BOOK_STATE_MESSAGE('O', "The Order Book State message relays information on session state changes."),

    /**
     * This message will be generated for anonymous instruments in ASX Trade
     */
    ADD_ORDER_NO_PARTICIPANT_ID_MESSAGE('A', "This message will be generated for anonymous instruments in ASX Trade"),

    /**
     * This message will be generated for non-anonymous instruments in ASX Trade
     */
    ADD_ORDER_PARTICIPANT_ID_MESSAGE('F', "This message will be generated for non-anonymous instruments in ASX Trade"),

    /**
     * This message is sent whenever an order in the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E', "This message is sent whenever an order in the book is executed in whole or in part."),

    /**
     * This message is sent when an order in the book is executed in whole or in part with a price different than the initial display price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C', "This message is sent when an order in the book is executed in whole or in part with a price different than the initial display price."),

    /**
     * This message is sent whenever an order in the book has been replaced. The remaining quantity from the original order is no longer accessible and must be removed.
     */
    ORDER_REPLACE_MESSAGE('U', "This message is sent whenever an order in the book has been replaced. The remaining quantity from the original order is no longer accessible and must be removed."),

    /**
     * This message is sent whenever an order in the book is deleted. There will be no remaining quantity, so the order should be removed from the book.
     */
    ORDER_DELETE_MESSAGE('D', "This message is sent whenever an order in the book is deleted. There will be no remaining quantity, so the order should be removed from the book."),

    /**
     * The Trade Message is designed to provide details for executions in dark order books and reporting the individual legs of traded combinations.
     */
    TRADE_MESSAGE('P', "The Trade Message is designed to provide details for executions in dark order books and reporting the individual legs of traded combinations."),

    /**
     * This message is used when auctions occur. The message provides the changes in equilibrium (auction) price. Note that subtracting the Ask Quantity from the Bid Quantity will yield the Surplus Volume.
     */
    EQUILIBRIUM_PRICE_UPDATE_MESSAGE('Z', "This message is used when auctions occur. The message provides the changes in equilibrium (auction) price. Note that subtracting the Ask Quantity from the Bid Quantity will yield the Surplus Volume."),

    /**
     * The end of snapshot message is sent at the end of a Glimpse snapshot and returns the current ASX ITCH sequence number to be used when connecting to the ASX ITCH feed.
     */
    END_OF_SNAPSHOT_MESSAGE('G', "The end of snapshot message is sent at the end of a Glimpse snapshot and returns the current ASX ITCH sequence number to be used when connecting to the ASX ITCH feed.");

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
            case 'R' -> Optional.of(ORDER_BOOK_DIRECTORY_MESSAGE);
            case 'M' -> Optional.of(COMBINATION_ORDER_BOOK_DIRECTORY_MESSAGE);
            case 'L' -> Optional.of(TICK_SIZE_TABLE_ENTRY_MESSAGE);
            case 'S' -> Optional.of(SYSTEM_EVENT_MESSAGE);
            case 'O' -> Optional.of(ORDER_BOOK_STATE_MESSAGE);
            case 'A' -> Optional.of(ADD_ORDER_NO_PARTICIPANT_ID_MESSAGE);
            case 'F' -> Optional.of(ADD_ORDER_PARTICIPANT_ID_MESSAGE);
            case 'E' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            case 'C' -> Optional.of(ORDER_EXECUTED_WITH_PRICE_MESSAGE);
            case 'U' -> Optional.of(ORDER_REPLACE_MESSAGE);
            case 'D' -> Optional.of(ORDER_DELETE_MESSAGE);
            case 'P' -> Optional.of(TRADE_MESSAGE);
            case 'Z' -> Optional.of(EQUILIBRIUM_PRICE_UPDATE_MESSAGE);
            case 'G' -> Optional.of(END_OF_SNAPSHOT_MESSAGE);
            default -> Optional.empty();
        };
    }
}
