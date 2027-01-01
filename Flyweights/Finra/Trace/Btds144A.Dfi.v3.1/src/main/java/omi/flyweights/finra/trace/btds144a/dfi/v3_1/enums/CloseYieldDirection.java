package omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums;

/**
 * Indicates the yield direction for the Daily Close Yield field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CloseYieldDirection {

    /**
     * Negative Yield
     */
    NEGATIVE_YIELD('-'),

    /**
     * Positive Or Zero Yield
     */
    POSITIVE_OR_ZERO_YIELD(' ');

    private static final CloseYieldDirection[] BY_WIRE = new CloseYieldDirection[256];

    static {
        for (CloseYieldDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CloseYieldDirection(char wire) {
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
    public static CloseYieldDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
