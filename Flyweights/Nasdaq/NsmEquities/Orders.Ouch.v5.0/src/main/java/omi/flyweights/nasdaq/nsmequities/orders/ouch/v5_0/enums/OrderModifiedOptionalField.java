package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Appendage Id
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderModifiedOptionalField {

    /**
     * Order Modified Optional UserRefIdx Enum
     */
    USERREFIDX((short) 28),

    /**
     * Order Modified Optional Shares Located Enum
     */
    SHARES_LOCATED((short) 25),

    /**
     * Order Modified Optional Locate Broker Enum
     */
    LOCATE_BROKER((short) 26);

    private static final OrderModifiedOptionalField[] BY_WIRE = new OrderModifiedOptionalField[256];

    static {
        for (OrderModifiedOptionalField value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderModifiedOptionalField(short wire) {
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
    public static OrderModifiedOptionalField get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
