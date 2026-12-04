package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.enums;

import java.util.Optional;

/**
 * Value identifying sequenced message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SequencedMessageType {

    /**
     * Acknowledges the receipt and acceptance of a valid Enter Order message. The data fields from the Enter Order message are echoed back, though accepted values may differ from entered values for some fields. Accepted messages are guaranteed to come before any Executed or Canceled messages for an order.
     */
    ORDER_ACCEPTED('A', "Acknowledges the receipt and acceptance of a valid Enter Order message. The data fields from the Enter Order message are echoed back, though accepted values may differ from entered values for some fields. Accepted messages are guaranteed to come before any Executed or Canceled messages for an order."),

    /**
     * Used to reject Enter Order messages, Cancel Order messages, and Replace Order messages.
     */
    ORDER_REJECTED('J', "Used to reject Enter Order messages, Cancel Order messages, and Replace Order messages."),

    /**
     * Acknowledges the receipt and acceptance of a valid Replace Order message. The data fields from the Replace Order message are echoed back, though accepted values may differ from entered values for some fields. Uses the Order State field to denote that a replace was accepted and then automatically canceled when the Order State is Not on book.
     */
    ORDER_REPLACED('U', "Acknowledges the receipt and acceptance of a valid Replace Order message. The data fields from the Replace Order message are echoed back, though accepted values may differ from entered values for some fields. Uses the Order State field to denote that a replace was accepted and then automatically canceled when the Order State is Not on book."),

    /**
     * Informs that an order has been canceled. This could be acknowledging a Cancel Order message, or the result of system cancellation. Order Canceled messages are sent when orders are suspended due to connection loss; more than one Order Canceled message may be received for the same order.
     */
    ORDER_CANCELED('C', "Informs that an order has been canceled. This could be acknowledging a Cancel Order message, or the result of system cancellation. Order Canceled messages are sent when orders are suspended due to connection loss; more than one Order Canceled message may be received for the same order."),

    /**
     * Returned when a partial or full fill occurs. In case of a combination order fill, one Order Executed message will be received per leg.
     */
    ORDER_EXECUTED('E', "Returned when a partial or full fill occurs. In case of a combination order fill, one Order Executed message will be received per leg."),

    /**
     * A positive response to a Mass Quote message. Every quote in a mass quote message must be responded to with an individual message (Mass Quote Acknowledgement or Mass Quote Rejection). If the individual quote in mass quote is accepted, the system sends two Mass Quote Acknowledgement messages, for bid and offer side.
     */
    MASS_QUOTE_ACKNOWLEDGEMENT('K', "A positive response to a Mass Quote message. Every quote in a mass quote message must be responded to with an individual message (Mass Quote Acknowledgement or Mass Quote Rejection). If the individual quote in mass quote is accepted, the system sends two Mass Quote Acknowledgement messages, for bid and offer side."),

    /**
     * A negative response to a Mass Quote message. If an individual quote in the mass quote is rejected, a single Mass Quote Rejection is sent for that quote with the Order Book Id populated. If all quotes in the mass quote message are rejected, only one Mass Quote Rejection is sent for the whole request, without an Order Book Id.
     */
    MASS_QUOTE_REJECTION('R', "A negative response to a Mass Quote message. If an individual quote in the mass quote is rejected, a single Mass Quote Rejection is sent for that quote with the Order Book Id populated. If all quotes in the mass quote message are rejected, only one Mass Quote Rejection is sent for the whole request, without an Order Book Id.");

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
            case 'A' -> Optional.of(ORDER_ACCEPTED);
            case 'J' -> Optional.of(ORDER_REJECTED);
            case 'U' -> Optional.of(ORDER_REPLACED);
            case 'C' -> Optional.of(ORDER_CANCELED);
            case 'E' -> Optional.of(ORDER_EXECUTED);
            case 'K' -> Optional.of(MASS_QUOTE_ACKNOWLEDGEMENT);
            case 'R' -> Optional.of(MASS_QUOTE_REJECTION);
            default -> Optional.empty();
        };
    }
}
