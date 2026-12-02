package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums;

/**
 * Indicates whether leg deals are suppressed. ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegDealSuppressed {

    /**
     * Leg Deals Are Suppressed
     */
    YES('Y'),

    /**
     * Leg Deals Are Not Suppressed
     */
    NO('N');

    private static final LegDealSuppressed[] BY_WIRE = new LegDealSuppressed[256];

    static {
        for (LegDealSuppressed value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegDealSuppressed(char wire) {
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
    public static LegDealSuppressed get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
