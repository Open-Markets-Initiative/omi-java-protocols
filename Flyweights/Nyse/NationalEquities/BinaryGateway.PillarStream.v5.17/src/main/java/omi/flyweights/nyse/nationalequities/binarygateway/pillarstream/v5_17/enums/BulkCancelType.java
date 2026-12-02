package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Cancellation scope and behavior code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BulkCancelType {

    /**
     * Cancel orders for the individual gateway session only. Cancel – Day; Directed Orders
     */
    SESSION_DAY_DIRECTED((short) 1),

    /**
     * Cancel orders for the individual gateway session only. Cancel – ALL orders
     */
    SESSION_ALL_ORDERS((short) 2),

    /**
     * Cancel orders for the individual gateway session only. Cancel – At the Opening; Day; Directed orders
     */
    SESSION_OPENING_DAY_DIRECTED((short) 3),

    /**
     * Cancel orders for the MPID. Cancel – At the Opening; Day; Directed orders
     */
    MPID_OPENING_DAY_DIRECTED((short) 4),

    /**
     * Cancel orders for the MPID. Cancel – Day; Directed orders
     */
    MPID_DAY_DIRECTED((short) 5),

    /**
     * Cancel orders for the MPID. Cancel – GTC orders (NYSE Arca &amp; American Options only)
     */
    MPID_GTC((short) 6),

    /**
     * Cancel orders for the MPID. Cancel – At the Opening and On Close orders
     */
    MPID_OPENING_CLOSE((short) 7),

    /**
     * Cancel orders for the MPID. Cancel – Day orders
     */
    MPID_DAY_ORDERS((short) 8),

    /**
     * Cancel orders for the MPID, and Block all new
     */
    MPID_CANCEL_BLOCK_NEW((short) 9),

    /**
     * Block all new order entry for the MPID
     */
    MPID_BLOCK_NEW((short) 10),

    /**
     * Unblock new order entry for the MPID
     */
    MPID_UNBLOCK_NEW((short) 11),

    /**
     * Cancel orders for the MPID. Cancel – Directed orders
     */
    MPID_DIRECTED_ORDERS((short) 12),

    /**
     * Cancel orders for the MPID. Cancel – Capital Commitment Orders
     */
    MPID_CAPITAL_COMMITMENT((short) 13);

    private static final BulkCancelType[] BY_WIRE = new BulkCancelType[256];

    static {
        for (BulkCancelType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BulkCancelType(short wire) {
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
    public static BulkCancelType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
