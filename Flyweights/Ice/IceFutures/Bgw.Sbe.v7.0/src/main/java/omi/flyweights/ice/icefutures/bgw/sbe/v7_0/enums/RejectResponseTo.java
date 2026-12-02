package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * rejectResponseTo
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectResponseTo {

    /**
     * Cancel
     */
    CANCEL((short) 1),

    /**
     * CancelReplace
     */
    CANCEL_REPLACE((short) 2),

    /**
     * NewOrder
     */
    NEW_ORDER((short) 3);

    private static final RejectResponseTo[] BY_WIRE = new RejectResponseTo[256];

    static {
        for (RejectResponseTo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectResponseTo(short wire) {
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
    public static RejectResponseTo get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
