package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v3_1_f.enums;

/**
 * This field indicates the absolute value of the percentage of deviation of the Near Indicative Clearing Price to the nearest Current Reference Price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceVariationIndicator {

    /**
     * Less than 1%
     */
    LESS_THAN_ONE_PERCENT('L'),

    /**
     * 1 to 1.99%
     */
    ONE_TO_ONE_POINT_NINE_NINE_PERCENT('1'),

    /**
     * 2 to 2.99%
     */
    TWO_TO_TWO_POINT_NINE_NINE_PERCENT('2'),

    /**
     * 3 to 3.99%
     */
    THREE_TO_THREE_POINT_NINE_NINE_PERCENT('3'),

    /**
     * 4 to 4.99%
     */
    FOUR_TO_FOUR_POINT_NINE_NINE_PERCENT('4'),

    /**
     * 5 to 5.99%
     */
    FIVE_TO_FIVE_POINT_NINE_NINE_PERCENT('5'),

    /**
     * 6 to 6.99%
     */
    SIX_TO_SIX_POINT_NINE_NINE_PERCENT('6'),

    /**
     * 7 to 7.99%
     */
    SEVEN_TO_SEVEN_POINT_NINE_NINE_PERCENT('7'),

    /**
     * 8 to 8.99%
     */
    EIGHT_TO_EIGHT_POINT_NINE_NINE_PERCENT('8'),

    /**
     * 9 to 9.99%
     */
    NINE_TO_NINE_POINT_NINE_NINE_PERCENT('9'),

    /**
     * 10 to 19.99%
     */
    TEN_TO_NINETEEN_POINT_NINE_NINE_PERCENT('A'),

    /**
     * 20 to 29.99%
     */
    TWENTY_TO_TWENTY_NINE_POINT_NINE_NINE_PERCENT('B'),

    /**
     * 30% or greater
     */
    THIRTY_PERCENT_OR_GREATER('C'),

    /**
     * Cannot be calculated
     */
    CANNOT_BE_CALCULATED(' ');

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
