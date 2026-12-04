package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * LULD National BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldNationalBboIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * National Best Bid And National Best Ask Are Executable
     */
    NATIONAL_BEST_BID_AND_NATIONAL_BEST_ASK_ARE_EXECUTABLE('A'),

    /**
     * National Best Bid Below Lower Limit Price Band Non Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_NON_EXECUTABLE('B'),

    /**
     * National Best Ask Above Upper Limit Price Band Non Executable
     */
    NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND_NON_EXECUTABLE('C'),

    /**
     * National Best Bid Below Lower And National Best Ask Above Upper Limit Price Bands Non Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BANDS_NON_EXECUTABLE('D'),

    /**
     * National Best Bid Equals Upper Limit Price Band National Best Bid Is In Limit State
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_NATIONAL_BEST_BID_IS_IN_LIMIT_STATE('E'),

    /**
     * National Best Offer Equals Lower Limit Price Band National Best Ask Is In Limit State
     */
    NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND_NATIONAL_BEST_ASK_IS_IN_LIMIT_STATE('F'),

    /**
     * National Best Bid Equals Upper Limit Price Band In Limit State And National Best Ask Above Upper Limit Price Band Non Executable
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_IN_LIMIT_STATE_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND_NON_EXECUTABLE('G'),

    /**
     * National Best Ask Equals Lower Limit Price Band In Limit State And National Best Bid Below Lower Limit Price Band Non Executable
     */
    NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND_IN_LIMIT_STATE_AND_NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_NON_EXECUTABLE('H'),

    /**
     * National Best Bid Equals Upper Limit Price Band And National Best Ask Equals Lower Limit Price Band Crossed Not In Limit State
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND_CROSSED_NOT_IN_LIMIT_STATE('I');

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
