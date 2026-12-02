package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * luldTier
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LuldTier {

    /**
     * NotApplicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Tier1NmsStock
     */
    TIER_1_NMS_STOCK((short) 1),

    /**
     * Tier2NmsStock
     */
    TIER_2_NMS_STOCK((short) 2);

    private static final LuldTier[] BY_WIRE = new LuldTier[256];

    static {
        for (LuldTier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LuldTier(short wire) {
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
    public static LuldTier get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
