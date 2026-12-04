package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Indicates whether the priority flag is lost or retained after modification
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PriorityFlag {

    /**
     * The priority flag was lost
     */
    LOST((short) 1),

    /**
     * The priority flag was retained
     */
    RETAINED((short) 2);

    private static final PriorityFlag[] BY_WIRE = new PriorityFlag[256];

    static {
        for (PriorityFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PriorityFlag(short wire) {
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
    public static PriorityFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
