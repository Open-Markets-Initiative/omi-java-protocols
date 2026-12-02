package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Response type: 1=Approve Manual Action Request, 2=Reject Manual Action Request.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ManualResponseType {

    /**
     * Approve Manual Action Request
     */
    APPROVE_MANUAL_ACTION_REQUEST((short) 1),

    /**
     * Reject Manual Action Request
     */
    REJECT_MANUAL_ACTION_REQUEST((short) 2);

    private static final ManualResponseType[] BY_WIRE = new ManualResponseType[256];

    static {
        for (ManualResponseType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ManualResponseType(short wire) {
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
    public static ManualResponseType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
