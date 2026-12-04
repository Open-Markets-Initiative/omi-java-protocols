package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * This message is sent every second for which at least one ITCH message is being generated. The message contains the number of seconds since the start of 1970-01-01 00:00:00 UTC, also called Unix Time
     */
    SECONDS_MESSAGE('T'),

    /**
     * At the start of each trading day, Order book directory messages are disseminated for all active securities, including halted securities, in the Genium INET Trading system. Intra-day transmissions of this message may occur when new order books are added to the system; updates to existing order books may also be represented by intra-day Order book Directory messages
     */
    ORDER_BOOK_DIRECTORY('R'),

    /**
     * Specialized directory message used when Combination order books are traded in the marketplace. It represents both standard combinations defined by the exchange and tailor-made combinations created by members. Intra-day transmissions may occur when new combination order books are added, typically for tailor-made combinations
     */
    COMBINATION_ORDER_BOOK_DIRECTORY('M'),

    /**
     * Contains information on a tick size for a price range. Together, all Tick Size messages with the same order book ID form a complete Tick Size Table. The number of decimals in prices are given by the Order Book Directory message for this order book
     */
    TICK_SIZE_TABLE_ENTRY('L'),

    /**
     * The system event message type is used to signal a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * The Order book state message relays information on state changes
     */
    ORDER_BOOK_STATE_MESSAGE('O'),

    /**
     * The Stressed Market Message is sent whenever the Stressed Market state has changed
     */
    STRESSED_MARKET_MESSAGE('K'),

    /**
     * The Exceptional Market Message is sent whenever the Exceptional Market state has changed
     */
    EXCEPTIONAL_MARKET_MESSAGE('X'),

    /**
     * Add Order Message. Indicates that a new order has been accepted by the Genium INET Trading system and was added to the displayable book. Generated for unattributed orders
     */
    ADD_ORDER_NO_MPID_ATTRIBUTION('A'),

    /**
     * Add Order Message. Indicates that a new order has been accepted by the Genium INET Trading system and was added to the displayable book. Generated for attributed orders and quotations
     */
    ADD_ORDER_WITH_MPID_ATTRIBUTION('F'),

    /**
     * Sent whenever an order on the book is executed in whole or in part. Multiple Order Executed Messages on the same order are cumulative
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Sent in the relatively rare event that an order on the book is executed in whole or in part with a price different than the initial display price. Combination orders on the book that execute are always represented by this message, with the Printable flag set to N
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * Sent whenever an existing order on the book has been modified through an alter action. The Side, Order book ID and attribution (if any) remain the same as the original order. NOTE: The Order Replace Message is not used, it remains in the ITCH specification for future reference
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Sent whenever an order on the book is being deleted. Order Deletes are also sent when an order with an undisclosed quantity is fully filled, when orders are suspended due to connection loss, and for all existing orders prior to an auction where market by order dissemination is disabled
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * Provides execution details for normal match events involving non-displayable order types, and is also used to publish individual cross trades
     */
    TRADE_MESSAGE('P'),

    /**
     * Used when auctions occur. The message provides the changes in equilibrium price. If any Price field has bit 31 set (the highest bit, MIN_INT) while all other bits are zero (decimal -2147483648), this means that no price is available
     */
    EQUILIBRIUM_PRICE_UPDATE('Z'),

    /**
     * Used to publish Quote Requests from clients
     */
    QUOTE_REQUEST_MESSAGE('q');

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
