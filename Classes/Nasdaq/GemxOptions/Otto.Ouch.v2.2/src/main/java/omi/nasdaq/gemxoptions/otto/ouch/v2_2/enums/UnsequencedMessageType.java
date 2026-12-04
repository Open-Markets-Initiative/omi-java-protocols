package omi.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

import java.util.Optional;

/**
 * Value identifying unsequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Long form of the New Order request provides full flexibility of configuring order attributes:
     */
    NEW_ORDER_LONG_FORM_MESSAGE('A', "Long form of the New Order request provides full flexibility of configuring order attributes:"),

    /**
     * Short format of the New Order request is a compact message (less than 50 bytes) with limited flexibility:
     */
    NEW_ORDER_SHORT_FORM_MESSAGE('B', "Short format of the New Order request is a compact message (less than 50 bytes) with limited flexibility:"),

    /**
     * Replace Order message is used to modify an existing order for both simple and complex instruments.
     */
    REPLACE_ORDER_MESSAGE('R', "Replace Order message is used to modify an existing order for both simple and complex instruments."),

    /**
     * The order to be deleted is identified by the ClOrdId field. If the order cannot be deleted, or cannot be found, the request is rejected.
     */
    CANCEL_ORDER_MESSAGE('C', "The order to be deleted is identified by the ClOrdId field. If the order cannot be deleted, or cannot be found, the request is rejected."),

    /**
     * This message is used to mass-delete multiple open orders based on the specified Scope. - If message contains invalid fields request is rejected.
     */
    MASS_CANCEL_MESSAGE('U', "This message is used to mass-delete multiple open orders based on the specified Scope. - If message contains invalid fields request is rejected."),

    /**
     * Cross Order message allows specifying two opposite sides to trade against each other. The primary side of the order is exposed in an auction if CrossType is set to A (Auction).
     */
    NEW_CROSS_ORDER_MESSAGE('X', "Cross Order message allows specifying two opposite sides to trade against each other. The primary side of the order is exposed in an auction if CrossType is set to A (Auction)."),

    /**
     * This is a variable length message where length is controlled by the number of legs in the instrument.
     */
    ADD_COMPLEX_INSTRUMENT_MESSAGE('S', "This is a variable length message where length is controlled by the number of legs in the instrument."),

    /**
     * The Modify Trade request is used to change clearing information on an existing trade as well as split a trade into multiple components with different clearing assignments.
     */
    MODIFY_TRADE_MESSAGE('M', "The Modify Trade request is used to change clearing information on an existing trade as well as split a trade into multiple components with different clearing assignments."),

    /**
     * The Member Kill Switch Request is used to block ability to enter new orders, alter existing orders, delete orders, and create complex instruments on NOM, ISE, GEMX and MRX.
     */
    MEMBER_KILL_SWITCH_REQUEST_MESSAGE('K', "The Member Kill Switch Request is used to block ability to enter new orders, alter existing orders, delete orders, and create complex instruments on NOM, ISE, GEMX and MRX."),

    /**
     * OTTO protocol specifies a number of notification message types that can be sent to the client optionally.
     */
    SUBSCRIPTION_REQUEST_MESSAGE('F', "OTTO protocol specifies a number of notification message types that can be sent to the client optionally.");

    private final char wire;

    private final String description;

    UnsequencedMessageType(char wire, String description) {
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
    public static Optional<UnsequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NEW_ORDER_LONG_FORM_MESSAGE);
            case 'B' -> Optional.of(NEW_ORDER_SHORT_FORM_MESSAGE);
            case 'R' -> Optional.of(REPLACE_ORDER_MESSAGE);
            case 'C' -> Optional.of(CANCEL_ORDER_MESSAGE);
            case 'U' -> Optional.of(MASS_CANCEL_MESSAGE);
            case 'X' -> Optional.of(NEW_CROSS_ORDER_MESSAGE);
            case 'S' -> Optional.of(ADD_COMPLEX_INSTRUMENT_MESSAGE);
            case 'M' -> Optional.of(MODIFY_TRADE_MESSAGE);
            case 'K' -> Optional.of(MEMBER_KILL_SWITCH_REQUEST_MESSAGE);
            case 'F' -> Optional.of(SUBSCRIPTION_REQUEST_MESSAGE);
            default -> Optional.empty();
        };
    }
}
