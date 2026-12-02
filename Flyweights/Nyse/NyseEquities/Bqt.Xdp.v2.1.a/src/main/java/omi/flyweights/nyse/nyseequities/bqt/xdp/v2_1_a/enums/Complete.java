package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums;

/**
 * Completion indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Complete {

    /**
     * Normal. Data is complete
     */
    NORMAL((short) 0),

    /**
     * An unrecoverable gap was experienced in the input stream, so data may not be complete
     */
    ABNORMAL((short) 1);

    private static final Complete[] BY_WIRE = new Complete[256];

    static {
        for (Complete value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Complete(short wire) {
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
    public static Complete get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
