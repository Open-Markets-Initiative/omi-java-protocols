package omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums;

/**
 * When Retail Price Improvement (RPI) interest is priced better than the Protected Best Bid or Offer (PBBO) by a minimum of $0.001, an indication of interest on the Bid, Offer, or both the Bid and Offer will identify that interest will be eligible to interact with incoming Retail Order interest.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RetailInterestIndicator {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Retail Interest On Bid Quote
     */
    RETAIL_INTEREST_ON_BID_QUOTE('A'),

    /**
     * Retail Interest On Offer Quote
     */
    RETAIL_INTEREST_ON_OFFER_QUOTE('B'),

    /**
     * Retail Interest On Both The Bid And Offer Quotes
     */
    RETAIL_INTEREST_ON_BOTH_THE_BID_AND_OFFER_QUOTES('C');

    private static final RetailInterestIndicator[] BY_WIRE = new RetailInterestIndicator[256];

    static {
        for (RetailInterestIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RetailInterestIndicator(char wire) {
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
    public static RetailInterestIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
