package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums;

/**
 * massActionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionType {

    /**
     * RELEASE_ORDERS_FROM_SUSPENSION
     */
    RELEASE_ORDERS_FROM_SUSPENSION((short) 2),

    /**
     * CANCEL_ORDERS
     */
    CANCEL_ORDERS((short) 3),

    /**
     * CANCEL_AND_SUSPEND_ORDERS
     */
    CANCEL_AND_SUSPEND_ORDERS((short) 4),

    /**
     * SESSION_GROUP_QUERY
     */
    SESSION_GROUP_QUERY((short) 5);

    private static final MassActionType[] BY_WIRE = new MassActionType[256];

    static {
        for (MassActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionType(short wire) {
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
    public static MassActionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
