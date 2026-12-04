package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Defines the TesTradSesStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TesTradSesStatus {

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
     * Pre Close
     */
    PRE_CLOSE((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TesTradSesStatus[] BY_WIRE = new TesTradSesStatus[256];

    static {
        for (TesTradSesStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TesTradSesStatus(short wire) {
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
    public static TesTradSesStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
