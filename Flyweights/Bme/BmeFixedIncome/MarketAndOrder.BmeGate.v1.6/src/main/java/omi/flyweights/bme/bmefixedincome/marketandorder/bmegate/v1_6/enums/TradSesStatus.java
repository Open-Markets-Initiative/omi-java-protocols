package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * Trading session status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradSesStatus {

    /**
     * Halted
     */
    HALTED((short) 1),

    /**
     * Open
     */
    OPEN((short) 2),

    /**
     * Closed
     */
    CLOSED((short) 3),

    /**
     * Pre Open Not Started
     */
    PRE_OPEN_NOT_STARTED((short) 4),

    /**
     * Pre Close
     */
    PRE_CLOSE((short) 5),

    /**
     * Request Rejected
     */
    REQUEST_REJECTED((short) 6);

    private static final TradSesStatus[] BY_WIRE = new TradSesStatus[256];

    static {
        for (TradSesStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradSesStatus(short wire) {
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
    public static TradSesStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
