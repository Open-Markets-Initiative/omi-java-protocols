package omi.flyweights.miax.sapphireoptions.topofmarket.mach.v2_0_a.enums;

/**
 * Restricted Option value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestrictedOption {

    /**
     * Sapphire will accept position closing orders only
     */
    ACCEPT_POSITION_CLOSING('Y'),

    /**
     * Sapphire will accept open and close positions
     */
    ACCEPT_OPEN_AND_CLOSE('N');

    private static final RestrictedOption[] BY_WIRE = new RestrictedOption[256];

    static {
        for (RestrictedOption value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestrictedOption(char wire) {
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
    public static RestrictedOption get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
