package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Long form of the New Order request provides full flexibility of configuring order attributes:
     */
    NEW_ORDER_LONG_FORM_MESSAGE('A'),

    /**
     * Short format of the New Order request is a compact message (less than 50 bytes) with limited flexibility:
     */
    NEW_ORDER_SHORT_FORM_MESSAGE('B'),

    /**
     * Replace Order message is used to modify an existing order for both simple and complex instruments.
     */
    REPLACE_ORDER_MESSAGE('R'),

    /**
     * The order to be deleted is identified by the ClOrdId field. If the order cannot be deleted, or cannot be found, the request is rejected.
     */
    CANCEL_ORDER_MESSAGE('C'),

    /**
     * This message is used to mass-delete multiple open orders based on the specified Scope. - If message contains invalid fields request is rejected.
     */
    MASS_CANCEL_MESSAGE('U'),

    /**
     * Cross Order message allows specifying two opposite sides to trade against each other. The primary side of the order is exposed in an auction if CrossType is set to A (Auction).
     */
    NEW_CROSS_ORDER_MESSAGE('X'),

    /**
     * This is a variable length message where length is controlled by the number of legs in the instrument.
     */
    ADD_COMPLEX_INSTRUMENT_MESSAGE('S'),

    /**
     * The Modify Trade request is used to change clearing information on an existing trade as well as split a trade into multiple components with different clearing assignments.
     */
    MODIFY_TRADE_MESSAGE('M'),

    /**
     * The Member Kill Switch Request is used to block ability to enter new orders, alter existing orders, delete orders, and create complex instruments on NOM, ISE, GEMX and MRX.
     */
    MEMBER_KILL_SWITCH_REQUEST_MESSAGE('K'),

    /**
     * OTTO protocol specifies a number of notification message types that can be sent to the client optionally.
     */
    SUBSCRIPTION_REQUEST_MESSAGE('F');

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
