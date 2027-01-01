package omi.flyweights.eurex.t7.edci.fbe.v14_1.enums;

/**
 * Defines the OrderOrigination values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderOrigination {

    /**
     * Order received from a direct access customer
     */
    DIRECT_ACCESS_CUSTOMER((short) 5),

    /**
     * Order received from a sponsored access customer
     */
    SPONSORED_ACCESS_CUSTOMER((short) 105),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final OrderOrigination[] BY_WIRE = new OrderOrigination[256];

    static {
        for (OrderOrigination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderOrigination(short wire) {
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
    public static OrderOrigination get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
