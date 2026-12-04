package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums;

/**
 * Code identifying this message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * Timestamp of seconds since midnight, used in combination with the nanoseconds timestamp of each message
     */
    TIME_STAMP_SECONDS_MESSAGE('T'),

    /**
     * Sent as a result of trade events at the system, group and Orderbook level
     */
    SYSTEM_EVENT_MESSAGE('S'),

    /**
     * Shows the Quantity Tick (Category) of a Security
     */
    QUANTITY_TICK_SIZE_MESSAGE('M'),

    /**
     * Shows the Price Tick (Category) of a Security
     */
    PRICE_TICK_SIZE_MESSAGE('L'),

    /**
     * Provides the basic reference data for the active Orderbooks for a specific OBM partition
     */
    ORDERBOOK_DIRECTORY_MESSAGE('R'),

    /**
     * Sent as a result of an Orderbook state or condition change
     */
    ORDERBOOK_TRADING_ACTION_MESSAGE('H'),

    /**
     * A new order has been accepted and added to the book; an Order Number and Quantity of zero carries the reference price
     */
    ADD_ORDER_MESSAGE('A'),

    /**
     * An order on the book has been executed in whole or in part
     */
    ORDER_EXECUTED_MESSAGE('E'),

    /**
     * An order on the book has been executed at a price different from its initial display price
     */
    ORDER_EXECUTED_WITH_PRICE_MESSAGE('C'),

    /**
     * Sent prior to the individual order execution and trade messages for an incoming order that executes in the CLOB or QDM order book
     */
    EXECUTION_SUMMARY_MESSAGE('Y'),

    /**
     * Informs about a trade without pre-trade transparency
     */
    TRADE_MESSAGE('P'),

    /**
     * Informs about a SIX Swiss Exchange mistrade decision
     */
    BROKEN_TRADE_MESSAGE('B'),

    /**
     * Sent whenever an order on the Orderbook is being cancelled
     */
    ORDER_DELETE_MESSAGE('D'),

    /**
     * Sent whenever an order on the Orderbook has been cancel-replaced
     */
    ORDER_REPLACE_MESSAGE('U'),

    /**
     * Sent during non-automatic matching periods telling the users what would happen if the book was uncrossed now
     */
    INDICATIVE_PRICE_QUANTITY_MESSAGE('I');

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
