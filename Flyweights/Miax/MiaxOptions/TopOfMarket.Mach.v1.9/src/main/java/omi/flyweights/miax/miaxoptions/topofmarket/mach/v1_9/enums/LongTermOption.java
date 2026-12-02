package omi.flyweights.miax.miaxoptions.topofmarket.mach.v1_9.enums;

/**
 * “Y” = Far month expiration, “N” = Near month expiration (as defined by MIAX rules)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LongTermOption {

    /**
     * Far Month Expiration As Defined By MIAX Rules
     */
    FAR_MONTH_EXPIRATION('Y'),

    /**
     * Near Month Expiration As Defined By MIAX Rules
     */
    NEAR_MONTH_EXPIRATION('N');

    private static final LongTermOption[] BY_WIRE = new LongTermOption[256];

    static {
        for (LongTermOption value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LongTermOption(char wire) {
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
    public static LongTermOption get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
