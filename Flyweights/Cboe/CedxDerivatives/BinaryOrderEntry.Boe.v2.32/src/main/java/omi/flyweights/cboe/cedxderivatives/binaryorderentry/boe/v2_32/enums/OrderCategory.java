package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums;

/**
 * Defines the OrderCategory values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCategory {

    /**
     * Not a Negotiated Trade
     */
    NOT_A_NEGOTIATED_TRADE((short) 0),

    /**
     * Privately Negotiated Trade On return fields, this field indicates whether Cboe deems the trade as utilising the Negotiated Transaction waiver under Mi- FID.
     */
    PRIVATELY_NEGOTIATED_TRADE((short) 3);

    private static final OrderCategory[] BY_WIRE = new OrderCategory[256];

    static {
        for (OrderCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderCategory(short wire) {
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
    public static OrderCategory get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
