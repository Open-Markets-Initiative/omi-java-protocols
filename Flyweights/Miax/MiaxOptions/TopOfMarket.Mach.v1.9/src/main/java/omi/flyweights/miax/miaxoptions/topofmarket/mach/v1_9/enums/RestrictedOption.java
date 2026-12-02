package omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.enums;

/**
 * “Y” = MIAX will accept position closing orders only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestrictedOption {

    /**
     * Miax Will Accept Position Closing Orders Only
     */
    ACCEPT_POSITION_CLOSING('Y'),

    /**
     * Miax Will Accept Open And Close Positions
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
