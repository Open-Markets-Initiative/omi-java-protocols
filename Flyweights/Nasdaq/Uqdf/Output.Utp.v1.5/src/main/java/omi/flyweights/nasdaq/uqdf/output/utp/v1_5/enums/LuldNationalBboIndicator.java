package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * LULD National BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldNationalBboIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * National Best Bid and National Best Ask are Executable
     */
    NATIONAL_BEST_BID_AND_NATIONAL_BEST_ASK_ARE_EXECUTABLE('A'),

    /**
     * National Best Bid below Lower Limit Price Band
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND('B'),

    /**
     * National Best Ask above Upper Limit Price Band
     */
    NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND('C'),

    /**
     * National Best Bid below Lower Limit Price Band and National Best Ask above Upper Limit Price Band
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND('D'),

    /**
     * National Best Bid equals Upper Limit Price Band
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND('E'),

    /**
     * National Best Offer equals Lower Limit Price Band
     */
    NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND('F'),

    /**
     * National Best Bid equals Upper Limit Price Band
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND('G'),

    /**
     * National Best Ask equals Lower Limit Price Band
     */
    NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND('H'),

    /**
     * National Best Bid equals Upper Limit Price Band and National Best Ask equals Lower Limit Price Band
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND('I');

    private static final LuldNationalBboIndicator[] BY_WIRE = new LuldNationalBboIndicator[256];

    static {
        for (LuldNationalBboIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LuldNationalBboIndicator(char wire) {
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
    public static LuldNationalBboIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
