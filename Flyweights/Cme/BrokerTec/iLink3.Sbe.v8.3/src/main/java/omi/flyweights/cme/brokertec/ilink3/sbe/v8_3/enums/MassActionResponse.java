package omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.enums;

/**
 * Specifies the action taken by CME when it received the Order Mass Action Request.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassActionResponse {

    /**
     * Rejected
     */
    REJECTED((short) 0),

    /**
     * Accepted
     */
    ACCEPTED((short) 1);

    private static final MassActionResponse[] BY_WIRE = new MassActionResponse[256];

    static {
        for (MassActionResponse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassActionResponse(short wire) {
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
    public static MassActionResponse get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
