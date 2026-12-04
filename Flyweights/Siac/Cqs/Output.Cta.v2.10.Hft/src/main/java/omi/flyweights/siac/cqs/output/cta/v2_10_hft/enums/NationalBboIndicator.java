package omi.flyweights.siac.cqs.output.cta.v2_10_hft.enums;

/**
 * Indicates the effect the new quote has on the National BBO
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NationalBboIndicator {

    /**
     * New quote did not meet the BBO requirements
     */
    QUOTE_NOT_INCLUDED_IN_BBO(' '),

    /**
     * No Best Bid Change No Best Offer Change
     */
    NO_BEST_BID_CHANGE_NO_BEST_OFFER_CHANGE('A'),

    /**
     * No Best Bid Change Quote Contains Best Offer
     */
    NO_BEST_BID_CHANGE_QUOTE_CONTAINS_BEST_OFFER('B'),

    /**
     * No Best Bid Change Best Offer Short Appendage
     */
    NO_BEST_BID_CHANGE_BEST_OFFER_SHORT_APPENDAGE('C'),

    /**
     * No Best Bid Change Best Offer Long Appendage
     */
    NO_BEST_BID_CHANGE_BEST_OFFER_LONG_APPENDAGE('D'),

    /**
     * No Best Bid Change No Best Offer
     */
    NO_BEST_BID_CHANGE_NO_BEST_OFFER('E'),

    /**
     * Quote Contains Best Bid No Best Offer Change
     */
    QUOTE_CONTAINS_BEST_BID_NO_BEST_OFFER_CHANGE('F'),

    /**
     * Quote Contains Best Bid Quote Contains Best Offer
     */
    QUOTE_CONTAINS_BEST_BID_QUOTE_CONTAINS_BEST_OFFER('G'),

    /**
     * Quote Contains Best Bid Best Offer Short Appendage
     */
    QUOTE_CONTAINS_BEST_BID_BEST_OFFER_SHORT_APPENDAGE('H'),

    /**
     * Quote Contains Best Bid Best Offer Long Appendage
     */
    QUOTE_CONTAINS_BEST_BID_BEST_OFFER_LONG_APPENDAGE('I'),

    /**
     * Quote Contains Best Bid No Best Offer
     */
    QUOTE_CONTAINS_BEST_BID_NO_BEST_OFFER('J'),

    /**
     * No Best Bid No Best Offer Change
     */
    NO_BEST_BID_NO_BEST_OFFER_CHANGE('K'),

    /**
     * No Best Bid Quote Contains Best Offer
     */
    NO_BEST_BID_QUOTE_CONTAINS_BEST_OFFER('L'),

    /**
     * No Best Bid Best Offer Short Appendage
     */
    NO_BEST_BID_BEST_OFFER_SHORT_APPENDAGE('M'),

    /**
     * No Best Bid Best Offer Long Appendage
     */
    NO_BEST_BID_BEST_OFFER_LONG_APPENDAGE('N'),

    /**
     * No Best Bid No Best Offer
     */
    NO_BEST_BID_NO_BEST_OFFER('O'),

    /**
     * Best Bid Short Appendage No Best Offer Change
     */
    BEST_BID_SHORT_APPENDAGE_NO_BEST_OFFER_CHANGE('P'),

    /**
     * Best Bid Long Appendage No Best Offer Change
     */
    BEST_BID_LONG_APPENDAGE_NO_BEST_OFFER_CHANGE('Q'),

    /**
     * Best Bid Short Appendage Quote Contains Best Offer
     */
    BEST_BID_SHORT_APPENDAGE_QUOTE_CONTAINS_BEST_OFFER('R'),

    /**
     * Best Bid Long Appendage Quote Contains Best Offer
     */
    BEST_BID_LONG_APPENDAGE_QUOTE_CONTAINS_BEST_OFFER('S'),

    /**
     * Best Bid Short Appendage Best Offer Short Appendage
     */
    BEST_BID_SHORT_APPENDAGE_BEST_OFFER_SHORT_APPENDAGE('T'),

    /**
     * Best Bid Long Appendage Best Offer Long Appendage
     */
    BEST_BID_LONG_APPENDAGE_BEST_OFFER_LONG_APPENDAGE('U'),

    /**
     * Best Bid Short Appendage No Best Offer
     */
    BEST_BID_SHORT_APPENDAGE_NO_BEST_OFFER('V'),

    /**
     * Best Bid Long Appendage No Best Offer
     */
    BEST_BID_LONG_APPENDAGE_NO_BEST_OFFER('W');

    private static final NationalBboIndicator[] BY_WIRE = new NationalBboIndicator[256];

    static {
        for (NationalBboIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NationalBboIndicator(char wire) {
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
    public static NationalBboIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
