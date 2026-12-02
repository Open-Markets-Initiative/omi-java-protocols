package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_2.enums;

/**
 * mDUpdateAction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdUpdateAction {

    /**
     * New.
     */
    NEW((short) 0),

    /**
     * Change.
     */
    CHANGE((short) 1),

    /**
     * Delete.
     */
    DELETE((short) 2),

    /**
     * Delete Thru - only for MBO.
     */
    DELETE_THRU((short) 3),

    /**
     * Delete From - only for MBO.
     */
    DELETE_FROM((short) 4),

    /**
     * Overlay - not used.
     */
    OVERLAY((short) 5);

    private static final MdUpdateAction[] BY_WIRE = new MdUpdateAction[256];

    static {
        for (MdUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdUpdateAction(short wire) {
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
    public static MdUpdateAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
