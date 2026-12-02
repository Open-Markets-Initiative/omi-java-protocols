package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_1_12.enums;

/**
 * Bit 0 – Variance (1: Variance Future, 0: Standard Future)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FuturesFlags {

    /**
     * Standard Block Flag
     */
    STANDARD((short) 0),

    /**
     * Variance Block Flag
     */
    VARIANCE((short) 1);

    private static final FuturesFlags[] BY_WIRE = new FuturesFlags[256];

    static {
        for (FuturesFlags value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FuturesFlags(short wire) {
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
    public static FuturesFlags get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
