package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Indicates the effect that the Limit Up-Limit Down Price Bands have on the FINRA Best Bid and FINRA Best Offer (FBBO)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinraBboLuldIndicator {

    /**
     * Limit Up Limit Down Not Applicable
     */
    LIMIT_UP_LIMIT_DOWN_NOT_APPLICABLE(' '),

    /**
     * Finra Best Bid Andor Finra Best Offer Are Executable
     */
    FINRA_BEST_BID_ANDOR_FINRA_BEST_OFFER_ARE_EXECUTABLE('A'),

    /**
     * FINRA Best Bid is Non-Executable
     */
    FINRA_BEST_BID_OUTSIDE_PRICE_BAND('B'),

    /**
     * FINRA Best Offer is Non-Executable
     */
    FINRA_BEST_OFFER_OUTSIDE_PRICE_BAND('C'),

    /**
     * FINRA Best Bid and FINRA Best Offer are Non-Executable
     */
    FINRA_BEST_BID_AND_FINRA_BEST_OFFER_OUTSIDE_PRICE_BAND('D');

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
