package omi.flyweights.nyse.nyseequities.integratedfeed.pillar.v2_5_a.enums;

/**
 * Significant Imbalance Values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SignificantImbalance {

    /**
     * Default
     */
    DEFAULT(' '),

    /**
     * The Current Imbalance Is Significant
     */
    THE_CURRENT_IMBALANCE_IS_SIGNIFICANT('Y');

    private static final SignificantImbalance[] BY_WIRE = new SignificantImbalance[256];

    static {
        for (SignificantImbalance value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SignificantImbalance(char wire) {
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
    public static SignificantImbalance get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
