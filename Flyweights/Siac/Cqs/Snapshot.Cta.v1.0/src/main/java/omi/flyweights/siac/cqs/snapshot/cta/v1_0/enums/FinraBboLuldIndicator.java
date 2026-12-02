package omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums;

/**
 * Indicates the affect that the Limit Up-Limit Down Price Bands have on the FINRA Best Bid and FINRA Best Offer
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinraBboLuldIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * Finra Best Bid And Or Finra Best Offer Are Executable
     */
    FINRA_BEST_BID_AND_OR_FINRA_BEST_OFFER_ARE_EXECUTABLE('A'),

    /**
     * Finra Best Bid Below Lower Limit Price Band And Finra Best Bid Is Non Executable
     */
    FINRA_BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_FINRA_BEST_BID_IS_NON_EXECUTABLE('B'),

    /**
     * Finra Best Offer Above Upper Limit Price Band And Finra Best Offer Is Non Executable
     */
    FINRA_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND_AND_FINRA_BEST_OFFER_IS_NON_EXECUTABLE('C'),

    /**
     * FINRA Best Bid below Lower Limit Price Band and FINRA Best Offer above Upper Limit Price Band - FINRA Best Bid and FINRA Best Offer are Non-Executable
     */
    BEST_BID_BELOW_LOWER_LIMIT_PRICE_BAND_AND_BEST_OFFER_ABOVE_UPPER_LIMIT_PRICE_BAND_BEST_BID_AND_BEST_OFFER_ARE_NON_EXECUTABLE_FOR_FINRA('D');

    private static final FinraBboLuldIndicator[] BY_WIRE = new FinraBboLuldIndicator[256];

    static {
        for (FinraBboLuldIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinraBboLuldIndicator(char wire) {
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
    public static FinraBboLuldIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
