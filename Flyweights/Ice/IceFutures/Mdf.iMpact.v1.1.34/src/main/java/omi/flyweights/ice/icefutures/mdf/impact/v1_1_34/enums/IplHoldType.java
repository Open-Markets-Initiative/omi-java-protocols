package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * IPL Hold Type: ‘S’ – IPL Hold Start, ‘E’ – IPL Hold End
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IplHoldType {

    /**
     * Interval Price Limit Hold Start
     */
    IPL_HOLD_START('S'),

    /**
     * Interval Price Limit Hold End
     */
    IPL_HOLD_END('E');

    private static final IplHoldType[] BY_WIRE = new IplHoldType[256];

    static {
        for (IplHoldType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IplHoldType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static IplHoldType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
