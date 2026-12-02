package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums;

/**
 * "Y" for Anonymous enabled, "N" for Anonymous disabled.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AnonymousSetting {

    /**
     * Anonymous Enabled
     */
    ANONYMOUS_ENABLED('Y'),

    /**
     * Anonymous Disabled
     */
    ANONYMOUS_DISABLED('N');

    private static final AnonymousSetting[] BY_WIRE = new AnonymousSetting[256];

    static {
        for (AnonymousSetting value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AnonymousSetting(char wire) {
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
    public static AnonymousSetting get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
