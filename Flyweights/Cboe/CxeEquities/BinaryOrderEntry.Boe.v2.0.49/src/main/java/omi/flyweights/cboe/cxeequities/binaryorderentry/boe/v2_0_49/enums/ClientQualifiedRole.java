package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_49.enums;

/**
 * Defines the ClientQualifiedRole values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClientQualifiedRole {

    /**
     * None - Only applicable if using a reserved value for ClientID
     */
    NONE((short) 0),

    /**
     * Firm or legal entity (LEI)
     */
    FIRM_OR_LEGAL_ENTITY((short) 23),

    /**
     * Natural person
     */
    NATURAL_PERSON((short) 24);

    private static final ClientQualifiedRole[] BY_WIRE = new ClientQualifiedRole[256];

    static {
        for (ClientQualifiedRole value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClientQualifiedRole(short wire) {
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
    public static ClientQualifiedRole get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
