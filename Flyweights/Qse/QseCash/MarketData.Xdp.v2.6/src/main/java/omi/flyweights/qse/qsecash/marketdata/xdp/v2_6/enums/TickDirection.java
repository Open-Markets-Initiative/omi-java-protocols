package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Symbol of the variation of the price versus the previous (traded or reference) price, valid values: ‘+’ - positive ‘-‘ - negative ‘0’ - no variation or data field not significant Null - not significant
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TickDirection {

    /**
     * Positive
     */
    POSITIVE('+'),

    /**
     * Negative
     */
    NEGATIVE('-'),

    /**
     * No Variation Or Data Field Not Significant
     */
    NO_VARIATION_OR_DATA_FIELD_NOT_SIGNIFICANT('0');

    private static final TickDirection[] BY_WIRE = new TickDirection[256];

    static {
        for (TickDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TickDirection(char wire) {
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
    public static TickDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
