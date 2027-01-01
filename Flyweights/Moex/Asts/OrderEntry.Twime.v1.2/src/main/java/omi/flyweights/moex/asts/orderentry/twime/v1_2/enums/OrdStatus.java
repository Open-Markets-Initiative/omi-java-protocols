package omi.flyweights.moex.asts.orderentry.twime.v1_2.enums;

/**
 * OrdStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OrdStatus {

    /**
     * New
     */
    NEW((byte) 0),

    /**
     * Partially filled
     */
    P_FILLED((byte) 1),

    /**
     * Filled
     */
    FILLED((byte) 2),

    /**
     * Canceled
     */
    CANCELED((byte) 4),

    /**
     * Pending Cancel (i.e. result of Order Cancel Request)
     */
    P_CANCELED((byte) 6),

    /**
     * Suspended
     */
    SUSPENDED((byte) 9);

    private static final OrdStatus[] BY_WIRE = new OrdStatus[256];

    static {
        for (OrdStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OrdStatus(byte wire) {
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
    public static OrdStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
