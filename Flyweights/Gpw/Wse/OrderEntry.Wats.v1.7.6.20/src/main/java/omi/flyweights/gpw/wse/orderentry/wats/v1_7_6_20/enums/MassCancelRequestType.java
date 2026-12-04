package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Mass cancel request type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelRequestType {

    /**
     * Cancel orders for a security
     */
    CANCEL_FOR_SECURITY((short) 1),

    /**
     * Cancel all orders
     */
    CANCEL_ALL_ORDERS((short) 7),

    /**
     * Cancel orders for a market segment
     */
    CANCEL_ORDERS_FOR_MARKET_SEGMENT((short) 9);

    private static final MassCancelRequestType[] BY_WIRE = new MassCancelRequestType[256];

    static {
        for (MassCancelRequestType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelRequestType(short wire) {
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
    public static MassCancelRequestType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
