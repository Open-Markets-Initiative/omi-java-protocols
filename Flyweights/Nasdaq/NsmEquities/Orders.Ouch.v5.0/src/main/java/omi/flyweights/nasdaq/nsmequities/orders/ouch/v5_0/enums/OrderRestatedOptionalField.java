package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderRestatedOptionalField {

    /**
     * Order Restated Optional Display Quantity Enum
     */
    DISPLAY_QUANTITY((short) 22),

    /**
     * Order Restated Optional Display Price Enum
     */
    DISPLAY_PRICE((short) 23),

    /**
     * Order Restated Optional SecondaryOrdRefNum Enum
     */
    SECONDARYORDREFNUM((short) 1),

    /**
     * Order Restated Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28);

    private static final OrderRestatedOptionalField[] BY_WIRE = new OrderRestatedOptionalField[256];

    static {
        for (OrderRestatedOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderRestatedOptionalField(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderRestatedOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
