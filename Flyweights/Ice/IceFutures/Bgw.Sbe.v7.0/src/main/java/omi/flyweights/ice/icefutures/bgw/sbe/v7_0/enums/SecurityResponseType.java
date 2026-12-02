package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * securityResponseType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityResponseType {

    /**
     * AcceptedSecurityAsDefined
     */
    ACCEPTED_SECURITY_AS_DEFINED((short) 1),

    /**
     * AcceptedSecurityPerRequest
     */
    ACCEPTED_SECURITY_PER_REQUEST((short) 4),

    /**
     * RejectedSecurityPerRequest
     */
    REJECTED_SECURITY_PER_REQUEST((short) 5),

    /**
     * SecurityAlreadyDefined
     */
    SECURITY_ALREADY_DEFINED((short) 10);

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
