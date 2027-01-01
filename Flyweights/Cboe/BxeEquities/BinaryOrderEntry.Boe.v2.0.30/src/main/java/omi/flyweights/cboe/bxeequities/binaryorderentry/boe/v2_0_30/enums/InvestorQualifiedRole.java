package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_30.enums;

/**
 * Defines the InvestorQualifiedRole values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InvestorQualifiedRole {

    /**
     * None - Only applicable if using a reserved value for InvestorID
     */
    NONE((short) 0),

    /**
     * Algorithm
     */
    ALGORITHM((short) 22),

    /**
     * Natural person
     */
    NATURAL_PERSON((short) 24);

    private static final InvestorQualifiedRole[] BY_WIRE = new InvestorQualifiedRole[256];

    static {
        for (InvestorQualifiedRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InvestorQualifiedRole(short wire) {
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
    public static InvestorQualifiedRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
