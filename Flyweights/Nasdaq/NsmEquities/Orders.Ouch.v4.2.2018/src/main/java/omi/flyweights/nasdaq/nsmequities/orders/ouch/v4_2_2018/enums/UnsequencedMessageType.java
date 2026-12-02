package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * The Enter Order Message lets you enter a new order into NASDAQ. Each new order must have an Order Token that is unique for that day and that logical OUCH account. If you send a valid order, you should receive an acknowledgement as an Accepted Message or an Atomically Accepted and Canceled Message. If you send an Enter Order Message with a previously used Order Token, the new order will be ignored.
     */
    ENTER_ORDER_MESSAGE('O'),

    /**
     * The Replace Order Message allows you to alter most of the attributes of an order in a single message. This is more efficient than canceling an existing order and immediately succeeding it with a new order. Replacing an order always gives it a new timestamp for its time priority on the book. If you wish you simply partially cancel an order and retain its time priority, send a Cancel Order Message instead.
     */
    REPLACE_ORDER_MESSAGE('U'),

    /**
     * The Cancel Order Message is used to request that an order be canceled or reduced. In the Cancel Order Message, you must specify the new "intended order size" for the order. The "intended order size" is the maximum number of shares that can be executed in total after the cancel is applied.
     */
    CANCEL_ORDER_MESSAGE('X'),

    /**
     * The Modify Order Message is used to request modifications that will not affect order priority on the book unless the share amount is increased. Since priority of the order does not change (exception noted), allowed modifications are restricted to only the ones specified in the message details below.
     */
    MODIFY_ORDER_MESSAGE('M'),

    /**
     * The Trade Now Message is used to request that an order remove against any available shares of locking contra-side orders. Usage of the Trade Now Message will not affect order priority on the book
     */
    TRADE_NOW_MESSAGE('N');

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
