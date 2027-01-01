package omi.flyweights.siac.cqs.output.cta.v2_12_b.enums;

/**
 * Indicates the effect the new quote has on the Best Odd Lot (OL) Bid and/or Best Odd Lot (OL) Offer, and whether BOLO appendages follow
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BoloIndicator {

    /**
     * No Ol Best Bid Change No Ol Best Offer Change
     */
    NO_OL_BEST_BID_CHANGE_NO_OL_BEST_OFFER_CHANGE('A'),

    /**
     * No Ol Best Bid Change Quote Contains Ol Best Offer
     */
    NO_OL_BEST_BID_CHANGE_QUOTE_CONTAINS_OL_BEST_OFFER('B'),

    /**
     * No Ol Best Bid Change Ol Best Offer Appendage
     */
    NO_OL_BEST_BID_CHANGE_OL_BEST_OFFER_APPENDAGE('C'),

    /**
     * No Ol Best Bid Change No Ol Best Offer
     */
    NO_OL_BEST_BID_CHANGE_NO_OL_BEST_OFFER('D'),

    /**
     * Quote Contains Ol Best Bid No Ol Best Offer Change
     */
    QUOTE_CONTAINS_OL_BEST_BID_NO_OL_BEST_OFFER_CHANGE('E'),

    /**
     * Quote Contains Ol Best Bid Quote Contains Ol Best Offer
     */
    QUOTE_CONTAINS_OL_BEST_BID_QUOTE_CONTAINS_OL_BEST_OFFER('F'),

    /**
     * Quote Contains Ol Best Bid Ol Best Offer Appendage
     */
    QUOTE_CONTAINS_OL_BEST_BID_OL_BEST_OFFER_APPENDAGE('G'),

    /**
     * Quote Contains Ol Best Bid No Ol Best Offer
     */
    QUOTE_CONTAINS_OL_BEST_BID_NO_OL_BEST_OFFER('H'),

    /**
     * No Ol Best Bid No Ol Best Offer Change
     */
    NO_OL_BEST_BID_NO_OL_BEST_OFFER_CHANGE('I'),

    /**
     * No Ol Best Bid Quote Contains Ol Best Offer
     */
    NO_OL_BEST_BID_QUOTE_CONTAINS_OL_BEST_OFFER('J'),

    /**
     * No Ol Best Bid Ol Best Offer Appendage
     */
    NO_OL_BEST_BID_OL_BEST_OFFER_APPENDAGE('K'),

    /**
     * No Ol Best Bid No Ol Best Offer
     */
    NO_OL_BEST_BID_NO_OL_BEST_OFFER('L'),

    /**
     * Ol Best Bid Appendage No Ol Best Offer Change
     */
    OL_BEST_BID_APPENDAGE_NO_OL_BEST_OFFER_CHANGE('M'),

    /**
     * Ol Best Bid Appendage Quote Contains Ol Best Offer
     */
    OL_BEST_BID_APPENDAGE_QUOTE_CONTAINS_OL_BEST_OFFER('N'),

    /**
     * Ol Best Bid Appendage Ol Best Offer Appendage
     */
    OL_BEST_BID_APPENDAGE_OL_BEST_OFFER_APPENDAGE('O'),

    /**
     * Ol Best Bid Appendage No Ol Best Offer
     */
    OL_BEST_BID_APPENDAGE_NO_OL_BEST_OFFER('P');

    private static final BoloIndicator[] BY_WIRE = new BoloIndicator[256];

    static {
        for (BoloIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BoloIndicator(char wire) {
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
    public static BoloIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
