package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * bulkAction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BulkAction {

    /**
     * Cancel
     */
    CANCEL((short) 0),

    /**
     * CancelAndBlock
     */
    CANCEL_AND_BLOCK((short) 1),

    /**
     * Unblock
     */
    UNBLOCK((short) 2);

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
