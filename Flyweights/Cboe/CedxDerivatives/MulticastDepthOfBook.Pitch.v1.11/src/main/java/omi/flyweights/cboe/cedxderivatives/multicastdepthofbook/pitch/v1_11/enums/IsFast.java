package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums;

/**
 * LPP obligations
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IsFast {

    /**
     * Normal
     */
    NORMAL((short) 0),

    /**
     * Fast
     */
    FAST((short) 1);

    private static final IsFast[] BY_WIRE = new IsFast[256];

    static {
        for (IsFast value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IsFast(short wire) {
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
    public static IsFast get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
