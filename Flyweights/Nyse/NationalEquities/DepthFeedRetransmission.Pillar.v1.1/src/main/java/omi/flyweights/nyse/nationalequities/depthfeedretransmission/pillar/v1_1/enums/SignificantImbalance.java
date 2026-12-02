package omi.flyweights.nyse.nationalequities.depthfeedretransmission.pillar.v1_1.enums;

/**
 * Indicates whether the current Imbalance is significant.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SignificantImbalance {

    /**
     * The Current Imbalance Is Significant
     */
    THE_CURRENT_IMBALANCE_IS_SIGNIFICANT('Y'),

    /**
     * Default Value Till A Future Implementation Date
     */
    DEFAULT_VALUE_TILL_A_FUTURE_IMPLEMENTATION_DATE(' ');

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
