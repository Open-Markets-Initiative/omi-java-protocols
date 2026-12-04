package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Identifies the Limit Up Limit Down tier of the security symbol
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldTier {

    /**
     * Luld Not Applicable
     */
    LULD_NOT_APPLICABLE('0'),

    /**
     * Luld Tier 1 Security
     */
    LULD_TIER_1_SECURITY('1'),

    /**
     * Luld Tier 2 Security
     */
    LULD_TIER_2_SECURITY('2');

    private static final LuldTier[] BY_WIRE = new LuldTier[256];

    static {
        for (LuldTier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LuldTier(char wire) {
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
    public static LuldTier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
