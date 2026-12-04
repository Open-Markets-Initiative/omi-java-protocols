package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_67.enums;

/**
 * iOIQuantity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IoiQuantity {

    /**
     * Small
     */
    SMALL((short) 1),

    /**
     * Medium
     */
    MEDIUM((short) 2),

    /**
     * Large
     */
    LARGE((short) 3),

    /**
     * Undisclosed_Quantity
     */
    UNDISCLOSED_QUANTITY((short) 4);

    private static final IoiQuantity[] BY_WIRE = new IoiQuantity[256];

    static {
        for (IoiQuantity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IoiQuantity(short wire) {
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
    public static IoiQuantity get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
