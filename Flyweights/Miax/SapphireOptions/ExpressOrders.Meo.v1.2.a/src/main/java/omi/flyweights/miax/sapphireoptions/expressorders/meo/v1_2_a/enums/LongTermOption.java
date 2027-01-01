package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_2_a.enums;

/**
 * Long term option
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LongTermOption {

    /**
     * Far Month Expiration As Defined By Sapphire Rules
     */
    FAR_MONTH_EXPIRATION_AS_DEFINED_BY_SAPPHIRE_RULES('Y'),

    /**
     * Near Month Expiration As Defined By Sapphire Rules
     */
    NEAR_MONTH_EXPIRATION_AS_DEFINED_BY_SAPPHIRE_RULES('N');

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
