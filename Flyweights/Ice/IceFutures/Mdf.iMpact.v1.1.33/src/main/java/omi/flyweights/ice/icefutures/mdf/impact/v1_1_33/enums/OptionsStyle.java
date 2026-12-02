package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * OptionsStyle: ‘A’ – American, ‘E’ – European, ‘0’ – None, ‘3’ – Asian, ‘4’ – One Time
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionsStyle {

    /**
     * American
     */
    AMERICAN('A'),

    /**
     * European
     */
    EUROPEAN('E'),

    /**
     * None
     */
    NONE('0'),

    /**
     * Asian
     */
    ASIAN('3'),

    /**
     * One Time
     */
    ONE_TIME('4');

    private static final OptionsStyle[] BY_WIRE = new OptionsStyle[256];

    static {
        for (OptionsStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionsStyle(char wire) {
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
    public static OptionsStyle get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
