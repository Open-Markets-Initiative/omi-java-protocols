package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums;

/**
 * rejectionOrigin
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RejectionOrigin {

    /**
     * PLP_Queue
     */
    PLP_QUEUE((short) 1),

    /**
     * rejectionOrigin
     */
    NO_VALUE((short) 255);

    private static final RejectionOrigin[] BY_WIRE = new RejectionOrigin[256];

    static {
        for (RejectionOrigin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RejectionOrigin(short wire) {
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
    public static RejectionOrigin get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
