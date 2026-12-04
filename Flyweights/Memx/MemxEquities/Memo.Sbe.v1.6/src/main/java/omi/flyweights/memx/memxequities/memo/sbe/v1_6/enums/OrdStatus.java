package omi.flyweights.memx.memxequities.memo.sbe.v1_6.enums;

/**
 * The status of the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW((short) 1),

    /**
     * PartialFilled
     */
    PARTIAL_FILLED((short) 2),

    /**
     * Filled
     */
    FILLED((short) 3),

    /**
     * Canceled
     */
    CANCELED((short) 4),

    /**
     * PendingCancel
     */
    PENDING_CANCEL((short) 5),

    /**
     * Rejected
     */
    REJECTED((short) 6),

    /**
     * PendingNew
     */
    PENDING_NEW((short) 7),

    /**
     * PendingReplace
     */
    PENDING_REPLACE((short) 8),

    /**
     * Expired
     */
    EXPIRED((short) 9),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255);

    private static final OrdStatus[] BY_WIRE = new OrdStatus[256];

    static {
        for (OrdStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrdStatus(short wire) {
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
    public static OrdStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
