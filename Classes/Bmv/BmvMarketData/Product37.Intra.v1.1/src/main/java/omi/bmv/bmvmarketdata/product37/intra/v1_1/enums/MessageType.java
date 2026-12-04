package omi.bmv.bmvmarketdata.product37.intra.v1_1.enums;

import java.util.Optional;

/**
 * Code identifying the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * When the order is accepted by the BMV central system, this message is disseminated to the relevant media.
     */
    ORDER_ADITION_MESSAGE(16707, "When the order is accepted by the BMV central system, this message is disseminated to the relevant media."),

    /**
     * The message is disseminated as soon as there is a match in the BMV's electronic system.
     */
    EXECUTION_OF_ORDERS_MESSAGE(17219, "The message is disseminated as soon as there is a match in the BMV's electronic system."),

    /**
     * This message indicates the fully elimination of an order in the trading floor
     */
    ORDER_CANCELLATION_MESSAGE(17475, "This message indicates the fully elimination of an order in the trading floor"),

    /**
     * Message sent when the order modifies any of its data, the system assigns it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date, and Folio, and the new priority assignment in the electronic book appears in the New Date and Folio fields.
     */
    ORDER_CHANGE_MESSAGE(17987, "Message sent when the order modifies any of its data, the system assigns it a new priority in the electronic book, the order to be replaced is identified with the original Instrument, Date, and Folio, and the new priority assignment in the electronic book appears in the New Date and Folio fields.");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 16707 -> Optional.of(ORDER_ADITION_MESSAGE);
            case 17219 -> Optional.of(EXECUTION_OF_ORDERS_MESSAGE);
            case 17475 -> Optional.of(ORDER_CANCELLATION_MESSAGE);
            case 17987 -> Optional.of(ORDER_CHANGE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
