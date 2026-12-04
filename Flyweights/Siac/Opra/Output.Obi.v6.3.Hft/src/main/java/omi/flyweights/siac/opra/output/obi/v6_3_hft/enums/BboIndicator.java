package omi.flyweights.siac.opra.output.obi.v6_3_hft.enums;

/**
 * Indicates the effect the new quote has on the Best Bid and/or the Best Offer.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BboIndicator {

    /**
     * No Best Bid change Or Best Offer change
     */
    NO_BEST_BID_CHANGE_OR_BEST_OFFER_CHANGE('A'),

    /**
     * No Best Bid change Quote contains Best Offer
     */
    NO_BEST_BID_CHANGE_QUOTE_CONTAINS_BEST_OFFER('B'),

    /**
     * No Best Bid Change Best Offer Appendage
     */
    NO_BEST_BID_CHANGE_BEST_OFFER_APPENDAGE('C'),

    /**
     * No Best Bid Change No Best Offer
     */
    NO_BEST_BID_CHANGE_NO_BEST_OFFER('D'),

    /**
     * Quote contains Best Bid, No Best Offer Change
     */
    QUOTE_CONTAINS_BEST_BID_NO_BEST_OFFER_CHANGE('E'),

    /**
     * Quote contains Best Bid, Quote contains Best Offer
     */
    QUOTE_CONTAINS_BEST_BID_QUOTE_CONTAINS_BEST_OFFER('F'),

    /**
     * Quote contains Best Bid, Best Offer Appendage
     */
    QUOTE_CONTAINS_BEST_BID_BEST_OFFER_APPENDAGE('G'),

    /**
     * Quote contains Best Bid, No Best Offer
     */
    QUOTE_CONTAINS_BEST_BID_NO_BEST_OFFER('H'),

    /**
     * No Best Bid, No Best Offer Change
     */
    NO_BEST_BID_NO_BEST_OFFER_CHANGE('I'),

    /**
     * No Best Bid, Quote contains Best Offer
     */
    NO_BEST_BID_QUOTE_CONTAINS_BEST_OFFER('J'),

    /**
     * No Best Bid, Best Offer Appendage
     */
    NO_BEST_BID_BEST_OFFER_APPENDAGE('K'),

    /**
     * No Best Bid, No Best Offer
     */
    NO_BEST_BID_NO_BEST_OFFER('L'),

    /**
     * Best Bid Appendage, No Best Offer Change
     */
    BEST_BID_APPENDAGE_NO_BEST_OFFER_CHANGE('M'),

    /**
     * Best Bid Appendage, Quote contains Best Offer
     */
    BEST_BID_APPENDAGE_QUOTE_CONTAINS_BEST_OFFER('N'),

    /**
     * Best Bid Appendage, Best Offer Appendage
     */
    BEST_BID_APPENDAGE_BEST_OFFER_APPENDAGE('O'),

    /**
     * Best Bid Appendage, No Best Offer
     */
    BEST_BID_APPENDAGE_NO_BEST_OFFER('P'),

    /**
     * not included in the BBO
     */
    NOT_INCLUDED_IN_THE_BBO(' ');

    private static final BboIndicator[] BY_WIRE = new BboIndicator[256];

    static {
        for (BboIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BboIndicator(char wire) {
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
    public static BboIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
