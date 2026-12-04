package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * The field contains a symbol of Gamma indicator from the current session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SymbolGamma {

    /**
     * Positive Value
     */
    POSITIVE_VALUE('+'),

    /**
     * Negative Value
     */
    NEGATIVE_VALUE('-'),

    /**
     * Zero Value
     */
    ZERO_VALUE(' ');

    private static final SymbolGamma[] BY_WIRE = new SymbolGamma[256];

    static {
        for (SymbolGamma value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SymbolGamma(char wire) {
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
    public static SymbolGamma get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
