package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.enums;

/**
 * Deviation percentage of Near Indicative Clearing Price to Current Reference Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceVariationIndicator {

    /**
     * Less Than 1%
     */
    LESS_THAN_1('L'),

    /**
     * One To One Point Nine Nine Percent
     */
    ONE_TO_ONE_POINT_NINE_NINE_PERCENT('1'),

    /**
     * Two To Two Point Nine Nine Percent
     */
    TWO_TO_TWO_POINT_NINE_NINE_PERCENT('2'),

    /**
     * Three To Three Point Nine Nine Percent
     */
    THREE_TO_THREE_POINT_NINE_NINE_PERCENT('3'),

    /**
     * Four To Four Point Nine Nine Percent
     */
    FOUR_TO_FOUR_POINT_NINE_NINE_PERCENT('4'),

    /**
     * Five To Five Point Nine Nine Percent
     */
    FIVE_TO_FIVE_POINT_NINE_NINE_PERCENT('5'),

    /**
     * Six To Six Point Nine Nine Percent
     */
    SIX_TO_SIX_POINT_NINE_NINE_PERCENT('6'),

    /**
     * Seven To Seven Point Nine Nine Percent
     */
    SEVEN_TO_SEVEN_POINT_NINE_NINE_PERCENT('7'),

    /**
     * Eight To Eight Point Nine Nine Percent
     */
    EIGHT_TO_EIGHT_POINT_NINE_NINE_PERCENT('8'),

    /**
     * Nine To Nine Point Nine Nine Percent
     */
    NINE_TO_NINE_POINT_NINE_NINE_PERCENT('9'),

    /**
     * Ten To Nineteen Point Nine Nine Percent
     */
    TEN_TO_NINETEEN_POINT_NINE_NINE_PERCENT('A'),

    /**
     * Twenty To Twenty Nine Point Nine Nine Percent
     */
    TWENTY_TO_TWENTY_NINE_POINT_NINE_NINE_PERCENT('B'),

    /**
     * Thirty Percent Or Greater
     */
    THIRTY_PERCENT_OR_GREATER('C'),

    /**
     * Cannot Be Calculated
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
