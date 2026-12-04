package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

/**
 * Whether the order is a pegged order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NewOrderOrderSubType {

    /**
     * Order
     */
    ORDER((short) 0),

    /**
     * Pegged Order
     */
    PEGGED_ORDER((short) 5),

    /**
     * Random Peak Size
     */
    RANDOM_PEAK_SIZE((short) 51),

    /**
     * Offset
     */
    OFFSET((short) 55);

    private static final NewOrderOrderSubType[] BY_WIRE = new NewOrderOrderSubType[256];

    static {
        for (NewOrderOrderSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NewOrderOrderSubType(short wire) {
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
    public static NewOrderOrderSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
