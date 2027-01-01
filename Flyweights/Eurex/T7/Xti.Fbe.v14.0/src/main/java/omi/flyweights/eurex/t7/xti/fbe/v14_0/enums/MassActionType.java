package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the MassActionType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionType {

    /**
     * Suspend quotes
     */
    SUSPEND_QUOTES((short) 1),

    /**
     * Release quotes from suspension
     */
    RELEASE_QUOTES((short) 2),

    /**
     * Suspend and delete Quotes
     */
    SUSPEND_DELETE_QUOTES((short) 3),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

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
