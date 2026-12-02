package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_20.enums;

/**
 * Indicates whether the Bats EBBO used to collar this update includes the Primary Market quotes: P = Includes Primary N = Excludes Primary - = Not specified
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IncludesPrimary {

    /**
     * Includes Primary
     */
    INCLUDES_PRIMARY('P'),

    /**
     * Excludes Primary
     */
    EXCLUDES_PRIMARY('N'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-');

    private static final IncludesPrimary[] BY_WIRE = new IncludesPrimary[256];

    static {
        for (IncludesPrimary value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IncludesPrimary(char wire) {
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
    public static IncludesPrimary get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
