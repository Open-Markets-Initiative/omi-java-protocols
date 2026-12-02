package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Acknowledgement type indicating the result or status of the order action.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckType {

    /**
     * New Interest acknowledgement.
     */
    NEW_INTEREST((short) 1),

    /**
     * Order priority update with a new OrderID.
     */
    ORDER_PRIORITY_UPDATE_NEW_ID((short) 2),

    /**
     * Order priority update with the same OrderID.
     */
    ORDER_PRIORITY_UPDATE_SAME_ID((short) 3),

    /**
     * Acknowledgement of a Bulk Cancel request.
     */
    BULK_CANCEL_ACK((short) 4),

    /**
     * Cancel request is pending.
     */
    PENDING_CANCEL((short) 5),

    /**
     * Cancel/Replace request is pending.
     */
    PENDING_REPLACE((short) 6),

    /**
     * Modify request is pending.
     */
    PENDING_MODIFY((short) 7),

    /**
     * Order has been replaced.
     */
    REPLACED((short) 8),

    /**
     * Order has been modified.
     */
    MODIFIED((short) 9),

    /**
     * Order is eligible for cross.
     */
    ELIGIBLE_FOR_CROSS((short) 10),

    /**
     * Order has been canceled.
     */
    CANCELED((short) 11),

    /**
     * Order is done for the trading day.
     */
    DONE_FOR_DAY((short) 12),

    /**
     * Billable cancel while adding liquidity.
     */
    BILLABLE_CANCEL_ADD_LIQUIDITY((short) 13),

    /**
     * Billable cancel while removing liquidity.
     */
    BILLABLE_CANCEL_REMOVE_LIQUIDITY((short) 14),

    /**
     * Billable cancel adding sub-dollar liquidity.
     */
    BILLABLE_CANCEL_SUB_DOLLAR_ADD((short) 15),

    /**
     * Billable cancel removing sub-dollar liquidity.
     */
    BILLABLE_CANCEL_SUB_DOLLAR_REMOVE((short) 16);

    private static final AckType[] BY_WIRE = new AckType[256];

    static {
        for (AckType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AckType(short wire) {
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
    public static AckType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
