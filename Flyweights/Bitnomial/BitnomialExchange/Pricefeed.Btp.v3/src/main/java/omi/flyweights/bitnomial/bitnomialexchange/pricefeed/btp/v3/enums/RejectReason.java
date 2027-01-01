package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.enums;

/**
 * See Login/out Reject Reason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * No request received, didn't receive a login within 1 s
     */
    NO_REQUEST_RECEIVED((short) 1),

    /**
     * Unauthorized
     */
    UNAUTHORIZED((short) 2),

    /**
     * Already logged in
     */
    ALREADY_LOGGED_IN((short) 3),

    /**
     * Bad protocol version
     */
    BAD_PROTOCOL_VERSION((short) 4);

    private static final RejectReason[] BY_WIRE = new RejectReason[256];

    static {
        for (RejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectReason(short wire) {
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
    public static RejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
