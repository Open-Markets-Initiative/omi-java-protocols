package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums;

/**
 * Bursatility Indices Sign: " " - Positive, "_" - Negative
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BursatilityIndicesSign {

    /**
     * Positive
     */
    POSITIVE(' '),

    /**
     * Negative
     */
    NEGATIVE('_');

    private static final BursatilityIndicesSign[] BY_WIRE = new BursatilityIndicesSign[256];

    static {
        for (BursatilityIndicesSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BursatilityIndicesSign(char wire) {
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
    public static BursatilityIndicesSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
