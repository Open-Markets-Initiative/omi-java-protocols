package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums;

/**
 * Market Data Request Reject reason code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdReqRejReason {

    /**
     * Unknown Security
     */
    UNKNOWN_SECURITY((short) 0),

    /**
     * Unknown or Invalid Message
     */
    UNKNOWN_MESSAGE((short) 1),

    /**
     * Unsupported Scope
     */
    UNSUPPORTED_SCOPE((short) 2),

    /**
     * Other
     */
    OTHER((short) 3);

    private static final MdReqRejReason[] BY_WIRE = new MdReqRejReason[256];

    static {
        for (MdReqRejReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdReqRejReason(short wire) {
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
    public static MdReqRejReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
