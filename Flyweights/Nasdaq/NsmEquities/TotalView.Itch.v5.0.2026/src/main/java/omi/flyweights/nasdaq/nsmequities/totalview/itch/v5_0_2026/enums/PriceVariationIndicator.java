package omi.flyweights.nasdaq.nsmequities.totalview.itch.v5_0_2026.enums;

/**
 * Indicates the absolute value of the percentage of deviation of the Near Indicative Clearing Price to the nearest Current Reference Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceVariationIndicator {

    /**
     * Less than 1%
     */
    LESS_THAN_1_PERCENT('L'),

    /**
     * 1 to 1.99%
     */
    LESS_THAN_2_PERCENT('1'),

    /**
     * 2 to 2.99%
     */
    LESS_THAN_3_PERCENT('2'),

    /**
     * 3 to 3.99%
     */
    LESS_THAN_4_PERCENT('3'),

    /**
     * 4 to 4.99%
     */
    LESS_THAN_5_PERCENT('4'),

    /**
     * 5 to 5.99%
     */
    LESS_THAN_6_PERCENT('5'),

    /**
     * 6 to 6.99%
     */
    LESS_THAN_7_PERCENT('6'),

    /**
     * 7 to 7.99%
     */
    LESS_THAN_8_PERCENT('7'),

    /**
     * 8 to 8.99%
     */
    LESS_THAN_9_PERCENT('8'),

    /**
     * 9 to 9.99%
     */
    LESS_THAN_10_PERCENT('9'),

    /**
     * 10 to 19.99%
     */
    LESS_THAN_20_PERCENT('A'),

    /**
     * 20 to 29.99%
     */
    LESS_THAN_30_PERCENT('B'),

    /**
     * 30% or greater
     */
    MORE_THAN_30_PERCENT('C'),

    /**
     * Cannot be calculated
     */
    NOT_AVAILABLE(' ');

    private static final PriceVariationIndicator[] BY_WIRE = new PriceVariationIndicator[256];

    static {
        for (PriceVariationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceVariationIndicator(char wire) {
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
    public static PriceVariationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
