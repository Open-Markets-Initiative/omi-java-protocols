package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums;

/**
 * securityResponseType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityResponseType {

    /**
     * ACCEPT_SECURITY_PROPOSAL_AS_IS
     */
    ACCEPT_SECURITY_PROPOSAL_AS_IS((short) 1),

    /**
     * REJECT_SECURITY_PROPOSAL
     */
    REJECT_SECURITY_PROPOSAL((short) 5),

    /**
     * ACCEPT_SECURITY_AS_PROPOSAL_WITH_REVISIONS
     */
    ACCEPT_SECURITY_AS_PROPOSAL_WITH_REVISIONS((short) 2);

    private static final SecurityResponseType[] BY_WIRE = new SecurityResponseType[256];

    static {
        for (SecurityResponseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityResponseType(short wire) {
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
    public static SecurityResponseType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
