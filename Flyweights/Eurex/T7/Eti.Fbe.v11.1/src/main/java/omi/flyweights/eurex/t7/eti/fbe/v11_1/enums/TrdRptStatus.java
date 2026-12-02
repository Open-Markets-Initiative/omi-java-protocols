package omi.flyweights.eurex.t7.eti.fbe.v11_1.enums;

/**
 * Defines the TrdRptStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TrdRptStatus {

    /**
     * Accepted
     */
    ACCEPTED((short) 0),

    /**
     * Rejected
     */
    REJECTED((short) 1),

    /**
     * Cancelled
     */
    CANCELLED((short) 2),

    /**
     * Pending new
     */
    PENDING_NEW((short) 4),

    /**
     * Pending Cancel
     */
    PENDING_CANCEL((short) 5),

    /**
     * Terminated
     */
    TERMINATED((short) 7),

    /**
     * Deemed verified
     */
    DEEMED_VERIFIED((short) 9),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TrdRptStatus[] BY_WIRE = new TrdRptStatus[256];

    static {
        for (TrdRptStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TrdRptStatus(short wire) {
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
    public static TrdRptStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
