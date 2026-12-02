package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Enter Order Message
     */
    ENTER_ORDER_MESSAGE('O'),

    /**
     * The Replace Order Message allows you to cancel and replace an existing order in a single message. This is more efficient than canceling an existing order and immediately succeeding it with a new order. Replacing an order always gives it a new timestamp for its time priority on the book. If you wish you simply partially cancel an order and retain its time priority, send a Cancel Order Message instead.
     */
    REPLACE_ORDER_MESSAGE('U'),

    /**
     * The Cancel Order Message is used to request that an order be canceled or reduced. In the Cancel Order Message, you must specify the new "intended order size" for the order. The "intended order size" is the maximum number of shares that can be executed in total after the cancel is applied.
     */
    CANCEL_ORDER_MESSAGE('X'),

    /**
     * The Modify Order Message is used to request modifications that will not affect order priority on the book. Since priority of the order does not change, allowed modifications are restricted. Increasing share amount is not allowed and requests to do so will be ignored.
     */
    MODIFY_ORDER_MESSAGE('M'),

    /**
     * The Account Query Request message can be used when recovering state to request the next available UserRefNum that can be used for identifying new transactions.
     */
    ACCOUNT_QUERY_MESSAGE('Q'),

    /**
     * The Mass Cancel Request message allows firms to initiate the cancellation of one or more orders that are currently booked at the exchange if they match the criteria specified in the request. If no optional criteria are specified then all orders for the specified firm on the account will be cancelled. Optional criteria can be specified in the Appendage field.
     */
    MASS_CANCEL_REQUEST_MESSAGE('C'),

    /**
     * The Disable Order Entry Request allows firms the ability to block submissions of new orders on a particular account.
     */
    DISABLE_ORDER_ENTRY_REQUEST_MESSAGE('D'),

    /**
     * The Enable Order Entry Request allows firms the ability to unblock submission of new orders on a particular account.
     */
    ENABLE_ORDER_ENTRY_REQUEST_MESSAGE('E');

    private static final UnsequencedMessageType[] BY_WIRE = new UnsequencedMessageType[256];

    static {
        for (UnsequencedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UnsequencedMessageType(char wire) {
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
    public static UnsequencedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
