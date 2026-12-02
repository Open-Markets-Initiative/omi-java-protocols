package omi.flyweights.cme.brokertec.ilink3.sbe.v8_4.enums;

/**
 * Type of security definition message response.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityResponseType {

    /**
     * Accept Security Proposal as is
     */
    ACCEPT_SECURITY_PROPOSALASIS((short) 1),

    /**
     * Accept Security proposal with revisions as indicated in the message
     */
    ACCEPT_SECURITYPROPOSALWITHREVISIONSASINDICATEDINTHEMESSAGE((short) 2),

    /**
     * Reject Security Proposal
     */
    REJECT_SECURITY_PROPOSAL((short) 5);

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
