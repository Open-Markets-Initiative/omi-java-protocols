package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Specifies cancel, block and cancel, or unblock action
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BulkAction {

    /**
     * No bulk action specified
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Cancel single-leg orders only
     */
    CANCEL_SINGLE_LEG_ONLY((short) 1),

    /**
     * Cancel complex orders only
     */
    CANCEL_COMPLEX_ONLY((short) 2),

    /**
     * Cancel both single-leg and complex orders
     */
    CANCEL_SINGLE_AND_COMPLEX((short) 3),

    /**
     * Block future quotes and cancel existing ones (Market Maker sessions only)
     */
    BLOCK_AND_CANCEL((short) 4),

    /**
     * Unblock previously blocked quotes (Market Maker sessions only)
     */
    UNBLOCK((short) 5);

    private static final BulkAction[] BY_WIRE = new BulkAction[256];

    static {
        for (BulkAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BulkAction(short wire) {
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
    public static BulkAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
