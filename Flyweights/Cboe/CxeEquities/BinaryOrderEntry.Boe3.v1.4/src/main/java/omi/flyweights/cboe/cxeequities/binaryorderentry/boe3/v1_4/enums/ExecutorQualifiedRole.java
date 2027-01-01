package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums;

/**
 * Required whenever an ExecutorID is specified
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutorQualifiedRole {

    /**
     * Only applicable if using a reserved value for ExecutorID
     */
    NONE((short) 0),

    /**
     * Algorithm
     */
    ALGORITHM((short) 22),

    /**
     * Natural Person
     */
    NATURAL_PERSON((short) 24);

    private static final ExecutorQualifiedRole[] BY_WIRE = new ExecutorQualifiedRole[256];

    static {
        for (ExecutorQualifiedRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecutorQualifiedRole(short wire) {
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
    public static ExecutorQualifiedRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
