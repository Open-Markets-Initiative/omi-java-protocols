package omi.flyweights.cboe.edgxoptions.multicasttop.pitch.v1_2_64.enums;

/**
 * Q = Max Quote Width (effective 12/07/26), R = Regular, V = Volatility.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WidthType {

    /**
     * Max Quote Width
     */
    MAX_QUOTE_WIDTH('Q'),

    /**
     * Regular
     */
    REGULAR('R'),

    /**
     * Volatility
     */
    VOLATILITY('V');

    private static final WidthType[] BY_WIRE = new WidthType[256];

    static {
        for (WidthType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WidthType(char wire) {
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
    public static WidthType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
