package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * The Execution Style
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OptionStyle {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * American
     */
    AMERICAN((short) 1),

    /**
     * European
     */
    EUROPEAN((short) 2),

    /**
     * Asian
     */
    ASIAN((short) 3);

    private static final OptionStyle[] BY_WIRE = new OptionStyle[256];

    static {
        for (OptionStyle value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OptionStyle(short wire) {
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
    public static OptionStyle get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
