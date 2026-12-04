package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_3.enums;

/**
 * Whether cancellation should apply to orders or quotes.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderMassCancelRequestOrderSubType {

    /**
     * Order
     */
    ORDER((short) 0),

    /**
     * Quote
     */
    QUOTE((short) 3);

    private static final OrderMassCancelRequestOrderSubType[] BY_WIRE = new OrderMassCancelRequestOrderSubType[256];

    static {
        for (OrderMassCancelRequestOrderSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderMassCancelRequestOrderSubType(short wire) {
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
    public static OrderMassCancelRequestOrderSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
