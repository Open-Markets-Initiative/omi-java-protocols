package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_47.enums;

/**
 * Exception indicator.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Exception {

    /**
     * Index With Hsil Defined Exceptional Rule Applied
     */
    INDEX_WITH_HSIL_DEFINED_EXCEPTIONAL_RULE_APPLIED('#'),

    /**
     * Normal Index
     */
    NORMAL_INDEX(' ');

    private static final Exception[] BY_WIRE = new Exception[256];

    static {
        for (Exception value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Exception(char wire) {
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
    public static Exception get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
