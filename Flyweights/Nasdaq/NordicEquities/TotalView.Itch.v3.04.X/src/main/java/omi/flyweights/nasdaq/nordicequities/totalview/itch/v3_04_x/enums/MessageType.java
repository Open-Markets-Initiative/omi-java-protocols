package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Signals a market or data feed handler event
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Indicates the current trading status of a security
     */
    ORDER_BOOK_TRADING_ACTION_MESSAGE('H'),

    /**
     * Disseminated for all active order books at the start of each trading day
     */
    ORDER_BOOK_DIRECTORY_MESSAGE('R'),

    /**
     * An order added to the book without Mpid attribution
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * An order added to the book with Mpid attribution
     */
    ADD_ORDER_MPID_ATTRIBUTION_MESSAGE('F'),

    /**
     * Sent whenever an order on the book is executed in whole or in part
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * An order executed at a price different to its display price
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * An order on the book modified by a partial cancellation
     */
    ORDER_CANCEL_MESSAGE('X'),

    /**
     * An order on the book being cancelled in full
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * An order book is flushed and all orders removed
     */
    ORDER_BOOK_FLUSH_MESSAGE('Y'),

    /**
     * An order on the book has been cancel replaced
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Execution details for a match involving non displayable order types
     */
    TRADE_MESSAGE('P'),

    /**
     * The cross process has completed for a specific security
     */
    CROSS_TRADE_MESSAGE('Q'),

    /**
     * An execution has been broken and cannot be reinstated
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * Net order imbalance indicator disseminated during a cross auction
     */
    NOII_MESSAGE('I'),

    /**
     * Auction on demand order imbalance indicator
     */
    MOII_MESSAGE('J'),

    /**
     * Summary information disseminated before the individual trades
     */
    EXECUTION_SUMMARY_MESSAGE('K');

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
