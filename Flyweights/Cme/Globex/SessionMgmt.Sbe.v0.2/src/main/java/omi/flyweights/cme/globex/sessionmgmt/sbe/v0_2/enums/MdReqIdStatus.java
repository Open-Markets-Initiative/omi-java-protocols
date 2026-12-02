package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums;

/**
 * Status of the request acknowledgement
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MdReqIdStatus {

    /**
     * Requested subscription scope is fully acknowledged
     */
    FULL_ACK((short) 0),

    /**
     * Requested subscription scope is partially acknowledged
     */
    PARTIAL_ACK((short) 1);

    private static final MdReqIdStatus[] BY_WIRE = new MdReqIdStatus[256];

    static {
        for (MdReqIdStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MdReqIdStatus(short wire) {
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
    public static MdReqIdStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
