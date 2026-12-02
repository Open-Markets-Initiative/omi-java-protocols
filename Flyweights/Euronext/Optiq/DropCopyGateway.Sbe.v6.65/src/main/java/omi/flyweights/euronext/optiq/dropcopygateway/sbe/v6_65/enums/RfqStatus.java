package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums;

/**
 * rFQStatus
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqStatus {

    /**
     * Alive
     */
    ALIVE((short) 0),

    /**
     * Confirmed
     */
    CONFIRMED((short) 1),

    /**
     * Canceled
     */
    CANCELED((short) 2),

    /**
     * Expired
     */
    EXPIRED((short) 3),

    /**
     * Automatically_Confirmed
     */
    AUTOMATICALLY_CONFIRMED((short) 4);

    private static final RfqStatus[] BY_WIRE = new RfqStatus[256];

    static {
        for (RfqStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqStatus(short wire) {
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
    public static RfqStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
