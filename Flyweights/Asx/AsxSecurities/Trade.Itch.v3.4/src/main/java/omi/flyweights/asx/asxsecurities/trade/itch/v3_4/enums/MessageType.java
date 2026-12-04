package omi.flyweights.asx.asxsecurities.trade.itch.v3_4.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message is sent every second for which at least one ASX ITCH message is being generated. The message contains the number of seconds since the start of 1970-01-01 00:00:00 UTC, also called Unix Time.
     */
    SECONDS_MESSAGE('T'),

    /**
     * At the start of each trading day, Order Book Directory messages are disseminated for all active instruments.
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R'),

    /**
     * The Combination Order Book Directory is a specialised directory message used for combinations. It represents both standard combinations defined by ASX, and tailor-made combinations created by customers.
     */
    COMBINATION_ORDER_BOOK_DIRECTORY_MESSAGE('M'),

    /**
     * This message contains information on a tick size for a price range. Together, all Tick Size messages with the same Order Book ID form a complete Tick Size Table. Each order book has a set of Tick Size Table Entries to define its tick size table.
     */
    TICK_SIZE_TABLE_ENTRY_MESSAGE('L'),

    /**
     * The system event message type is used to signal a market or data feed handler event.
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * The Order Book State message relays information on session state changes.
     */
    ORDER_BOOK_STATE_MESSAGE('O'),

    /**
     * This message will be generated for anonymous instruments in ASX Trade
     */
    ADD_ORDER_NO_PARTICIPANT_ID_MESSAGE('A'),

    /**
     * This message will be generated for non-anonymous instruments in ASX Trade
     */
    ADD_ORDER_PARTICIPANT_ID_MESSAGE('F'),

    /**
     * This message is sent whenever an order in the book is executed in whole or in part.
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * This message is sent when an order in the book is executed in whole or in part with a price different than the initial display price.
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * This message is sent whenever an order in the book has been replaced. The remaining quantity from the original order is no longer accessible and must be removed.
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * This message is sent whenever an order in the book is deleted. There will be no remaining quantity, so the order should be removed from the book.
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * The Trade Message is designed to provide details for executions in dark order books and reporting the individual legs of traded combinations.
     */
    TRADE_MESSAGE('P'),

    /**
     * This message is used when auctions occur. The message provides the changes in equilibrium (auction) price. Note that subtracting the Ask Quantity from the Bid Quantity will yield the Surplus Volume.
     */
    EQUILIBRIUM_PRICE_UPDATE_MESSAGE('Z'),

    /**
     * The end of snapshot message is sent at the end of a Glimpse snapshot and returns the current ASX ITCH sequence number to be used when connecting to the ASX ITCH feed.
     */
    END_OF_SNAPSHOT_MESSAGE('G');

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
