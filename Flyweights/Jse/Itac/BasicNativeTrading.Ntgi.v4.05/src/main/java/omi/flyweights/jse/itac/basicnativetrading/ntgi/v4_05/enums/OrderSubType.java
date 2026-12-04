package omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums;

/**
 * Whether the order is a pegged order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderSubType {

    /**
     * Order
     */
    ORDER((short) 0),

    /**
     * Pegged To Mid
     */
    PEGGED_TO_MID((short) 50),

    /**
     * Pegged To Bid
     */
    PEGGED_TO_BID((short) 51),

    /**
     * Pegged To Offer
     */
    PEGGED_TO_OFFER((short) 52);

    private static final OrderSubType[] BY_WIRE = new OrderSubType[256];

    static {
        for (OrderSubType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderSubType(short wire) {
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
    public static OrderSubType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
