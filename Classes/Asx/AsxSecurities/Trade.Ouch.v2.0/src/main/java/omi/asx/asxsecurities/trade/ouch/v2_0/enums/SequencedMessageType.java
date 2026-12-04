package omi.asx.asxsecurities.trade.ouch.v2_0.enums;

import java.util.Optional;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * The Order Accepted message acknowledges the receipt and acceptance of a valid Enter Order message. The data fields from the Enter Order message are echoed back in the Order Accepted message, but some of the accepted values may differ from the entered values for some fields, depending on the state of the order. If the order for example traded immediately at entry, the Order Accepted message will show the state of the order after the trade.
     */
    ORDER_ACCEPTED_MESSAGE('A', "The Order Accepted message acknowledges the receipt and acceptance of a valid Enter Order message. The data fields from the Enter Order message are echoed back in the Order Accepted message, but some of the accepted values may differ from the entered values for some fields, depending on the state of the order. If the order for example traded immediately at entry, the Order Accepted message will show the state of the order after the trade."),

    /**
     * This message is returned when an Enter Order, Replace Order, Cancel Order or Cancel By Order ID message is rejected
     */
    ORDER_REJECTED_MESSAGE('J', "This message is returned when an Enter Order, Replace Order, Cancel Order or Cancel By Order ID message is rejected"),

    /**
     * The Order Replaced message acknowledges the receipt and acceptance of a valid Replace Order message.
     */
    ORDER_REPLACED_MESSAGE('U', "The Order Replaced message acknowledges the receipt and acceptance of a valid Replace Order message."),

    /**
     * The Order Cancelled message informs the ASX Trade OUCH user that an order has been cancelled. This could be to acknowledge a Cancel Order or Cancel By Order Id message, or it could be as a result of system cancellation of an order.
     */
    ORDER_CANCELLED_MESSAGE('C', "The Order Cancelled message informs the ASX Trade OUCH user that an order has been cancelled. This could be to acknowledge a Cancel Order or Cancel By Order Id message, or it could be as a result of system cancellation of an order."),

    /**
     * The Order Executed message is returned when an order partially or fully trades.
     */
    ORDER_EXECUTED_MESSAGE('E', "The Order Executed message is returned when an order partially or fully trades.");

    private final char wire;

    private final String description;

    SequencedMessageType(char wire, String description) {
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
    public static Optional<SequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(ORDER_ACCEPTED_MESSAGE);
            case 'J' -> Optional.of(ORDER_REJECTED_MESSAGE);
            case 'U' -> Optional.of(ORDER_REPLACED_MESSAGE);
            case 'C' -> Optional.of(ORDER_CANCELLED_MESSAGE);
            case 'E' -> Optional.of(ORDER_EXECUTED_MESSAGE);
            default -> Optional.empty();
        };
    }
}
