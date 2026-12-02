package omi.flyweights.eurex.t7.xti.fbe.v11_0.enums;

/**
 * Defines the TargetSide values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TargetSide {

    /**
     * Buy
     */
    BUY((short) 1),

    /**
     * Sell
     */
    SELL((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TargetSide[] BY_WIRE = new TargetSide[256];

    static {
        for (TargetSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TargetSide(short wire) {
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
    public static TargetSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
