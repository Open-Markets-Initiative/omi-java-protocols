package omi.flyweights.okx.okxdigital.trade.sbe.v1_0.enums;

/**
 * Template id of the message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * PlaceOrderMessage
     */
    PLACE_ORDER_MESSAGE(1),

    /**
     * PlaceOrderResponseMessage
     */
    PLACE_ORDER_RESPONSE_MESSAGE(2),

    /**
     * PlaceOrdersMessage
     */
    PLACE_ORDERS_MESSAGE(3),

    /**
     * PlaceOrdersResponseMessage
     */
    PLACE_ORDERS_RESPONSE_MESSAGE(4),

    /**
     * AmendOrderMessage
     */
    AMEND_ORDER_MESSAGE(5),

    /**
     * AmendOrderResponseMessage
     */
    AMEND_ORDER_RESPONSE_MESSAGE(6),

    /**
     * AmendOrdersMessage
     */
    AMEND_ORDERS_MESSAGE(7),

    /**
     * AmendOrdersResponseMessage
     */
    AMEND_ORDERS_RESPONSE_MESSAGE(8),

    /**
     * CancelOrderMessage
     */
    CANCEL_ORDER_MESSAGE(9),

    /**
     * CancelOrderResponseMessage
     */
    CANCEL_ORDER_RESPONSE_MESSAGE(10),

    /**
     * CancelOrdersMessage
     */
    CANCEL_ORDERS_MESSAGE(11),

    /**
     * CancelOrdersResponseMessage
     */
    CANCEL_ORDERS_RESPONSE_MESSAGE(12);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
