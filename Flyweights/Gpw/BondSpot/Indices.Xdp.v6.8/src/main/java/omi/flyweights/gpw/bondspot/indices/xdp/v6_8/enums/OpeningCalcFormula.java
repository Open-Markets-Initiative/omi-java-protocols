package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Opening index calculation formula
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningCalcFormula {

    /**
     * Synthetic
     */
    SYNTHETIC('S'),

    /**
     * Chronological
     */
    CHRONOLOGICAL('O');

    private static final OpeningCalcFormula[] BY_WIRE = new OpeningCalcFormula[256];

    static {
        for (OpeningCalcFormula value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningCalcFormula(char wire) {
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
    public static OpeningCalcFormula get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
