package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Used to specify the order sub type.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrderSubType {

    /**
     * Order
     */
    ORDER((byte) 0),

    /**
     * Bi
     */
    BI((byte) 1),

    /**
     * Order Bdn
     */
    ORDER_BDN((byte) 3),

    /**
     * Pegged Order
     */
    PEGGED_ORDER((byte) 5),

    /**
     * Random
     */
    RANDOM((byte) 51);

    private static final OrderSubType[] BY_WIRE = new OrderSubType[256];

    static {
        for (OrderSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrderSubType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static OrderSubType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
