package omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums;

/**
 * Indicates the affect that the Limit Up-Limit Down Price Band changes have on the National Best Bid and National Best Offer
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NationalBboLuldIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * National Best Bid And Or National Best Offer Are Executable
     */
    NATIONAL_BEST_BID_AND_OR_NATIONAL_BEST_OFFER_ARE_EXECUTABLE('A'),

    /**
     * National Best Bid Below Lower Limit Price Band And Is Non Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_IS_NON_EXECUTABLE('B'),

    /**
     * National Best Offer Above Upper Limit Price Band And Is Non Executable
     */
    NATIONAL_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND_AND_IS_NON_EXECUTABLE('C'),

    /**
     * National Best Bid Below Lower Limit Price Band And National Best Offer Above Upper Limit Price Band Both Are Non Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND_BOTH_ARE_NON_EXECUTABLE('D'),

    /**
     * National Best Bid Equals Upper Limit Price Band And Is In Limit State
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_IS_IN_LIMIT_STATE('E'),

    /**
     * National Best Offer Equals Lower Limit Price Band And Is In Limit State
     */
    NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND_AND_IS_IN_LIMIT_STATE('F'),

    /**
     * National Best Bid Equals Upper Limit Price Band And Is In Limit State And National Best Offer Above Upper Limit Price Band And Is Non Executable
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_IS_IN_LIMIT_STATE_AND_NATIONAL_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND_AND_IS_NON_EXECUTABLE('G'),

    /**
     * National Best Bid Below Lower Limit Price Band And Is Non Executable And National Best Offer Equals Lower Limit Price Band And Is In Limit State
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_IS_NON_EXECUTABLE_AND_NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND_AND_IS_IN_LIMIT_STATE('H'),

    /**
     * National Best Bid Equals Upper Limit Price Band And National Best Offer Equals Lower Limit Price Band
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND('I');

    private static final NationalBboLuldIndicator[] BY_WIRE = new NationalBboLuldIndicator[256];

    static {
        for (NationalBboLuldIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NationalBboLuldIndicator(char wire) {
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
    public static NationalBboLuldIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
