package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Outcome of the mass cancel request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MassCancelStatus {

    /**
     * Rejected
     */
    REJECTED((short) 0),

    /**
     * Accepted
     */
    ACCEPTED((short) 7);

    private static final MassCancelStatus[] BY_WIRE = new MassCancelStatus[256];

    static {
        for (MassCancelStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MassCancelStatus(short wire) {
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
    public static MassCancelStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
