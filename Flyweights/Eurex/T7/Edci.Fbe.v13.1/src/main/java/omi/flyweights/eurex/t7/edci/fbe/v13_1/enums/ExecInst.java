package omi.flyweights.eurex.t7.edci.fbe.v13_1.enums;

/**
 * Defines the ExecInst values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecInst {

    /**
     * Persistent Order (FIX value 'H')
     */
    H((short) 1),

    /**
     * Non-persistent Order (FIX value 'Q')
     */
    Q((short) 2),

    /**
     * Persistent and non-persistent orders affected (FIX value 'H Q')
     */
    HQ((short) 3),

    /**
     * Persistent and Book or Cancel order (FIX value 'H 6')
     */
    H6((short) 5),

    /**
     * Non-persistent and Book or Cancel order (FIX value 'Q 6')
     */
    Q6((short) 6),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ExecInst[] BY_WIRE = new ExecInst[256];

    static {
        for (ExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecInst(short wire) {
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
    public static ExecInst get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
