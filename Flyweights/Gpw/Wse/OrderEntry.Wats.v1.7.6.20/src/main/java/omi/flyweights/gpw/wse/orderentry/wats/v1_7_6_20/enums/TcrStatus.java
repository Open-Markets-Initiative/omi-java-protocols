package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Status of the given order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TcrStatus {

    /**
     * New
     */
    NEW((short) 1),

    /**
     * Accepted
     */
    ACCEPTED((short) 2),

    /**
     * Rejected
     */
    REJECTED((short) 3),

    /**
     * Cancelled
     */
    CANCELLED((short) 4);

    private static final TcrStatus[] BY_WIRE = new TcrStatus[256];

    static {
        for (TcrStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TcrStatus(short wire) {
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
    public static TcrStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
