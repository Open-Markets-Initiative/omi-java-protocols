package omi.okx.okxdigital.trade.sbe.v1_0.enums;

import java.util.Optional;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * PlaceOrderMessage
     */
    PLACE_ORDER_MESSAGE(1, "PlaceOrderMessage"),

    /**
     * PlaceOrderResponseMessage
     */
    PLACE_ORDER_RESPONSE_MESSAGE(2, "PlaceOrderResponseMessage"),

    /**
     * PlaceOrdersMessage
     */
    PLACE_ORDERS_MESSAGE(3, "PlaceOrdersMessage"),

    /**
     * PlaceOrdersResponseMessage
     */
    PLACE_ORDERS_RESPONSE_MESSAGE(4, "PlaceOrdersResponseMessage"),

    /**
     * AmendOrderMessage
     */
    AMEND_ORDER_MESSAGE(5, "AmendOrderMessage"),

    /**
     * AmendOrderResponseMessage
     */
    AMEND_ORDER_RESPONSE_MESSAGE(6, "AmendOrderResponseMessage"),

    /**
     * AmendOrdersMessage
     */
    AMEND_ORDERS_MESSAGE(7, "AmendOrdersMessage"),

    /**
     * AmendOrdersResponseMessage
     */
    AMEND_ORDERS_RESPONSE_MESSAGE(8, "AmendOrdersResponseMessage"),

    /**
     * CancelOrderMessage
     */
    CANCEL_ORDER_MESSAGE(9, "CancelOrderMessage"),

    /**
     * CancelOrderResponseMessage
     */
    CANCEL_ORDER_RESPONSE_MESSAGE(10, "CancelOrderResponseMessage"),

    /**
     * CancelOrdersMessage
     */
    CANCEL_ORDERS_MESSAGE(11, "CancelOrdersMessage"),

    /**
     * CancelOrdersResponseMessage
     */
    CANCEL_ORDERS_RESPONSE_MESSAGE(12, "CancelOrdersResponseMessage");

    private final int wire;

    private final String description;

    TemplateId(int wire, String description) {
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
    public static Optional<TemplateId> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(PLACE_ORDER_MESSAGE);
            case 2 -> Optional.of(PLACE_ORDER_RESPONSE_MESSAGE);
            case 3 -> Optional.of(PLACE_ORDERS_MESSAGE);
            case 4 -> Optional.of(PLACE_ORDERS_RESPONSE_MESSAGE);
            case 5 -> Optional.of(AMEND_ORDER_MESSAGE);
            case 6 -> Optional.of(AMEND_ORDER_RESPONSE_MESSAGE);
            case 7 -> Optional.of(AMEND_ORDERS_MESSAGE);
            case 8 -> Optional.of(AMEND_ORDERS_RESPONSE_MESSAGE);
            case 9 -> Optional.of(CANCEL_ORDER_MESSAGE);
            case 10 -> Optional.of(CANCEL_ORDER_RESPONSE_MESSAGE);
            case 11 -> Optional.of(CANCEL_ORDERS_MESSAGE);
            case 12 -> Optional.of(CANCEL_ORDERS_RESPONSE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
