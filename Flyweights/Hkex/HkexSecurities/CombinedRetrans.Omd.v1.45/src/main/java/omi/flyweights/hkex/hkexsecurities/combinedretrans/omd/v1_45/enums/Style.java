package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.enums;

/**
 * Style of the warrant.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Style {

    /**
     * American Style
     */
    AMERICAN_STYLE('A'),

    /**
     * European Style
     */
    EUROPEAN_STYLE('E'),

    /**
     * Other
     */
    OTHER(' ');

    private static final Style[] BY_WIRE = new Style[256];

    static {
        for (Style value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Style(char wire) {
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
    public static Style get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
