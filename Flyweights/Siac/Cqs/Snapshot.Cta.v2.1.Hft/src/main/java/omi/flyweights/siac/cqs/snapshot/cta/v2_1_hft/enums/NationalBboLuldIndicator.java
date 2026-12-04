package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Indicates the effect that the Limit Up-Limit Down Price Band changes have on the National Best Bid and National Best Offer
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NationalBboLuldIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * National Best Bid Andor National Best Offer Are Executable
     */
    NATIONAL_BEST_BID_ANDOR_NATIONAL_BEST_OFFER_ARE_EXECUTABLE('A'),

    /**
     * National Best Bid is Non-Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND('B'),

    /**
     * National Best Offer is Non-Executable
     */
    NATIONAL_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND('C'),

    /**
     * National Best Bid and National Best Offer are Non-Executable
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND('D'),

    /**
     * National Best Bid is in Limit State
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND('E'),

    /**
     * National Best Offer is in Limit State
     */
    NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND('F'),

    /**
     * National Best Bid is in Limit State and National Best Offer is Non-Executable
     */
    NATIONAL_BEST_BID_EQUALS_UPPER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND('G'),

    /**
     * National Best Bid is Non-Executable and National Best Offer is in Limit State
     */
    NATIONAL_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_NATIONAL_BEST_OFFER_EQUALS_LOWER_LIMIT_PRICE_BAND('H'),

    /**
     * Crossed - NOT in Limit State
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
