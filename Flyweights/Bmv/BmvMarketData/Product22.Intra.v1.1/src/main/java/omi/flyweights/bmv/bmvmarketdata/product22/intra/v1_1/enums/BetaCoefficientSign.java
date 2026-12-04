package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums;

/**
 * Beta Coefficient Sign: " " - Positive, "_" - Negative
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BetaCoefficientSign {

    /**
     * Positive
     */
    POSITIVE(' '),

    /**
     * Negative
     */
    NEGATIVE('_');

    private static final BetaCoefficientSign[] BY_WIRE = new BetaCoefficientSign[256];

    static {
        for (BetaCoefficientSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BetaCoefficientSign(char wire) {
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
    public static BetaCoefficientSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
