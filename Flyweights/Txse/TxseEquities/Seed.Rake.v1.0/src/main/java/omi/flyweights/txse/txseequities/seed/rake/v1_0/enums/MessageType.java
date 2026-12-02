package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Higher-level protocol message type code identifying the payload that follows. Interpretation is protocol-specific.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Client-specified limit order.
     */
    LIMIT_ORDER_MESSAGE((byte) 76),

    /**
     * Client-specified market order.
     */
    MARKET_ORDER_MESSAGE((byte) 65),

    /**
     * Cancel all outstanding shares of an order.
     */
    CANCEL_ORDER_MESSAGE((byte) 67),

    /**
     * Request to modify an existing order without losing book priority.
     */
    MODIFY_ORDER_MESSAGE((byte) 77),

    /**
     * Replace an existing order with a new order, always losing priority.
     */
    REPLACE_ORDER_MESSAGE((byte) 82),

    /**
     * Cancels all resting orders matching the specified scope and optional filters.
     */
    MASS_CANCEL_MESSAGE((byte) 86),

    /**
     * Market-wide status representing the overall state of the trading session.
     */
    TRADING_SESSION_STATUS_MESSAGE((byte) 105),

    /**
     * Symbol definition containing instrument details and trading parameters. A DefineSymbol will be followed by a SymbolStatus message establishing the initial trading state for the symbol. Clients must treat a symbol as operationally HALTED while awaiting the accompanying SymbolStatus.
     */
    DEFINE_SYMBOL_MESSAGE((byte) 115),

    /**
     * Symbol-specific trading status representing the current state and restrictions for an individual security. A SymbolStatus is sent for every symbol, including those that open in the TRADING state. Clients must treat a symbol as operationally HALTED while awaiting the first SymbolStatus. Subsequent SymbolStatus messages are sent whenever the trading state or short-sale restriction changes.
     */
    SYMBOL_STATUS_MESSAGE((byte) 121),

    /**
     * Acknowledges acceptance of a submitted LimitOrder.
     */
    LIMIT_ORDER_ACCEPTED_MESSAGE((byte) 73),

    /**
     * The submitted limit order has been rejected by the Exchange.
     */
    LIMIT_ORDER_REJECTED_MESSAGE((byte) 85),

    /**
     * Acknowledges acceptance of a submitted MarketOrder.
     */
    MARKET_ORDER_ACCEPTED_MESSAGE((byte) 68),

    /**
     * The submitted market order has been rejected by the Exchange.
     */
    MARKET_ORDER_REJECTED_MESSAGE((byte) 84),

    /**
     * This order has been canceled. No shares are left on the Exchange. The Member will receive this message in response to a CancelOrder message, as well as unsolicited messages from the Exchange for various reasons.
     */
    ORDER_CANCELED_MESSAGE((byte) 88),

    /**
     * The requested CancelOrder has been rejected.
     */
    CANCEL_REJECTED_MESSAGE((byte) 87),

    /**
     * An order has been modified.
     */
    ORDER_MODIFIED_MESSAGE((byte) 89),

    /**
     * The requested ModifyOrder has been rejected.
     */
    MODIFY_REJECTED_MESSAGE((byte) 78),

    /**
     * Replace an existing order with a new order.
     */
    ORDER_REPLACED_MESSAGE((byte) 74),

    /**
     * The requested ReplaceOrder has been rejected.
     */
    REPLACE_REJECTED_MESSAGE((byte) 75),

    /**
     * An order has executed.
     */
    ORDER_EXECUTED_MESSAGE((byte) 69),

    /**
     * Informational message from the Exchange. Sent when the Exchange performs work on the Member's order, such as repricing after entry or a reserve replenishment. For a replenishment, the OrderId refers to the new displayed portion of the order. For a repricing, the OrderId is the new OrderId for the entire order. This message is informational.
     */
    ORDER_RESTATED_MESSAGE((byte) 70),

    /**
     * Notification that a self-match was detected and prevented according to the order's self-match prevention instructions. The message reports the quantity that would have executed, the quantity that was canceled, and the remaining quantity still active on the book.
     */
    SELF_MATCH_PREVENTED_MESSAGE((byte) 90),

    /**
     * The Mass Cancel has been accepted and is being processed.
     */
    MASS_CANCEL_ACCEPTED_MESSAGE((byte) 79),

    /**
     * The Mass Cancel has been rejected.
     */
    MASS_CANCEL_REJECTED_MESSAGE((byte) 80),

    /**
     * Confirms sweep completion. Sent after all affected orders have been canceled.
     */
    MASS_CANCEL_RESULT_MESSAGE((byte) 81);

    private static final MessageType[] BY_WIRE = new MessageType[256];

    static {
        for (MessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MessageType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessageType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
