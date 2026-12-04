package omi.nasdaq.uqdf.output.utp.v3_0_hft.enums;

import java.util.Optional;

/**
 * LULD National BBO Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LuldNationalBboIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' ', "Limit Up Limit Down Not Applicable"),

    /**
     * National Best Bid And National Best Ask Are Executable
     */
    NATIONAL_BEST_BID_AND_NATIONAL_BEST_ASK_ARE_EXECUTABLE('A', "National Best Bid And National Best Ask Are Executable"),

    /**
     * National Best Bid Below Lower Limit Price Band Non Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_NON_EXECUTABLE('B', "National Best Bid Below Lower Limit Price Band Non Executable"),

    /**
     * National Best Ask Above Upper Limit Price Band Non Executable
     */
    NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND_NON_EXECUTABLE('C', "National Best Ask Above Upper Limit Price Band Non Executable"),

    /**
     * National Best Bid Below Lower And National Best Ask Above Upper Limit Price Bands Non Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BANDS_NON_EXECUTABLE('D', "National Best Bid Below Lower And National Best Ask Above Upper Limit Price Bands Non Executable"),

    /**
     * National Best Bid Equals Upper Limit Price Band National Best Bid Is In Limit State
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_NATIONAL_BEST_BID_IS_IN_LIMIT_STATE('E', "National Best Bid Equals Upper Limit Price Band National Best Bid Is In Limit State"),

    /**
     * National Best Offer Equals Lower Limit Price Band National Best Ask Is In Limit State
     */
    NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND_NATIONAL_BEST_ASK_IS_IN_LIMIT_STATE('F', "National Best Offer Equals Lower Limit Price Band National Best Ask Is In Limit State"),

    /**
     * National Best Bid Equals Upper Limit Price Band In Limit State And National Best Ask Above Upper Limit Price Band Non Executable
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_IN_LIMIT_STATE_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND_NON_EXECUTABLE('G', "National Best Bid Equals Upper Limit Price Band In Limit State And National Best Ask Above Upper Limit Price Band Non Executable"),

    /**
     * National Best Ask Equals Lower Limit Price Band In Limit State And National Best Bid Below Lower Limit Price Band Non Executable
     */
    NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND_IN_LIMIT_STATE_AND_NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_NON_EXECUTABLE('H', "National Best Ask Equals Lower Limit Price Band In Limit State And National Best Bid Below Lower Limit Price Band Non Executable"),

    /**
     * National Best Bid Equals Upper Limit Price Band And National Best Ask Equals Lower Limit Price Band Crossed Not In Limit State
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND_CROSSED_NOT_IN_LIMIT_STATE('I', "National Best Bid Equals Upper Limit Price Band And National Best Ask Equals Lower Limit Price Band Crossed Not In Limit State");

    private final char wire;

    private final String description;

    LuldNationalBboIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<LuldNationalBboIndicator> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE);
            case 'A' -> Optional.of(NATIONAL_BEST_BID_AND_NATIONAL_BEST_ASK_ARE_EXECUTABLE);
            case 'B' -> Optional.of(NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_NON_EXECUTABLE);
            case 'C' -> Optional.of(NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND_NON_EXECUTABLE);
            case 'D' -> Optional.of(NATIONAL_BEST_BID_BELOW_LOWER_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BANDS_NON_EXECUTABLE);
            case 'E' -> Optional.of(NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_NATIONAL_BEST_BID_IS_IN_LIMIT_STATE);
            case 'F' -> Optional.of(NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND_NATIONAL_BEST_ASK_IS_IN_LIMIT_STATE);
            case 'G' -> Optional.of(NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_IN_LIMIT_STATE_AND_NATIONAL_BEST_ASK_ABOVE_UPPER_LIMIT_PRICE_BAND_NON_EXECUTABLE);
            case 'H' -> Optional.of(NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND_IN_LIMIT_STATE_AND_NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_NON_EXECUTABLE);
            case 'I' -> Optional.of(NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_ASK_EQUALS_LOWER_LIMIT_PRICE_BAND_CROSSED_NOT_IN_LIMIT_STATE);
            default -> Optional.empty();
        };
    }
}
