package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums;

/**
 * Correlation Coefficient Sign: " " - Positive, "_" - Negative
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorrelationCoefficientSign {

    /**
     * Positive
     */
    POSITIVE(' '),

    /**
     * Negative
     */
    NEGATIVE('_');

    private static final CorrelationCoefficientSign[] BY_WIRE = new CorrelationCoefficientSign[256];

    static {
        for (CorrelationCoefficientSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CorrelationCoefficientSign(char wire) {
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
    public static CorrelationCoefficientSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
