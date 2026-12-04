package omi.flyweights.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

/**
 * Whether the Mass Cancel Request was accepted or rejected.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelResponse {

    /**
     * Rejected
     */
    REJECTED((byte) 0),

    /**
     * Accepted
     */
    ACCEPTED((byte) 7);

    private static final MassCancelResponse[] BY_WIRE = new MassCancelResponse[256];

    static {
        for (MassCancelResponse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    MassCancelResponse(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MassCancelResponse get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
