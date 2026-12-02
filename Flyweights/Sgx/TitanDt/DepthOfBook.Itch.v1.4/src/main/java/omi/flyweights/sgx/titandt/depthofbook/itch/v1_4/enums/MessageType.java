package omi.flyweights.sgx.titandt.depthofbook.itch.v1_4.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Sent every second for which at least one Itch message is generated
     */
    SECONDS_MESSAGE('T'),

    /**
     * Disseminated at the start of each trading day for all active instruments
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Specialized directory message used when Combination Order Books are traded
     */
    COMBINATION_ORDER_BOOK_DIRECTORY_MESSAGE('M'),

    /**
     * Contains information on a tick size for a price range
     */
    TICK_SIZE_TABLE_ENTRY_MESSAGE('L'),

    /**
     * Signals a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Relays information on state changes
     */
    ORDER_BOOK_STATE_MESSAGE('O'),

    /**
     * A new order has been accepted and added to the displayable book
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * Sent whenever an order on the book is executed in whole or in part
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * Sent when an order executes at a price different than the initial display price
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * Sent whenever an order on the book has been replaced
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Sent whenever an order on the book is being deleted
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * Provides execution details for match events involving non displayable order types
     */
    TRADE_MESSAGE('P'),

    /**
     * Provides the changes in equilibrium price during auctions
     */
    EQUILIBRIUM_PRICE_UPDATE_MESSAGE('Z');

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
