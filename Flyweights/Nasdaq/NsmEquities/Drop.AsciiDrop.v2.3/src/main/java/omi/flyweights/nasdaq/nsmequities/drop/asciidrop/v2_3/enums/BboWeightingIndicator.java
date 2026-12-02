package omi.flyweights.nasdaq.nsmequities.drop.asciidrop.v2_3.enums;

/**
 * BBO weighting indicator.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboWeightingIndicator {

    /**
     * 0 = 0-0.2%
     */
    ZERO_TO_POINT_TWO_PERCENT('0'),

    /**
     * 1 = 0.2%-1%
     */
    POINT_TWO_TO_ONE_PERCENT('1'),

    /**
     * 2 = 1%-2%
     */
    ONE_TO_TWO_PERCENT('2'),

    /**
     * 3 = greater than 2%
     */
    GREATER_THAN_TWO_PERCENT('3');

    private static final BboWeightingIndicator[] BY_WIRE = new BboWeightingIndicator[256];

    static {
        for (BboWeightingIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BboWeightingIndicator(char wire) {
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
    public static BboWeightingIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
