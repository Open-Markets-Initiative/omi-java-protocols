package omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums;

/**
 * Retransmission status, effective only on the gateway reply
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResendStatus {

    /**
     * Complete
     */
    COMPLETE((short) 1),

    /**
     * Some of the requested data was not returned
     */
    PARTIALLY_COMPLETE((short) 2),

    /**
     * No Permission
     */
    NO_PERMISSION((short) 3),

    /**
     * Data Unavailable
     */
    DATA_UNAVAILABLE((short) 4);

    private static final ResendStatus[] BY_WIRE = new ResendStatus[256];

    static {
        for (ResendStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResendStatus(short wire) {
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
    public static ResendStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
