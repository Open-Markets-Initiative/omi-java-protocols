package omi.siac.cqs.output.cta.v2_11_b.enums;

import java.util.Optional;

/**
 * Indicates the effect the new quote has on the Best Odd Lot (OL) Bid and/or Best Odd Lot (OL) Offer, and whether BOLO appendages follow
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BoloIndicator {

    /**
     * No Ol Best Bid Change No Ol Best Offer Change
     */
    NO_OL_BEST_BID_CHANGE_NO_OL_BEST_OFFER_CHANGE('A', "No Ol Best Bid Change No Ol Best Offer Change"),

    /**
     * No Ol Best Bid Change Quote Contains Ol Best Offer
     */
    NO_OL_BEST_BID_CHANGE_QUOTE_CONTAINS_OL_BEST_OFFER('B', "No Ol Best Bid Change Quote Contains Ol Best Offer"),

    /**
     * No Ol Best Bid Change Ol Best Offer Appendage
     */
    NO_OL_BEST_BID_CHANGE_OL_BEST_OFFER_APPENDAGE('C', "No Ol Best Bid Change Ol Best Offer Appendage"),

    /**
     * No Ol Best Bid Change No Ol Best Offer
     */
    NO_OL_BEST_BID_CHANGE_NO_OL_BEST_OFFER('D', "No Ol Best Bid Change No Ol Best Offer"),

    /**
     * Quote Contains Ol Best Bid No Ol Best Offer Change
     */
    QUOTE_CONTAINS_OL_BEST_BID_NO_OL_BEST_OFFER_CHANGE('E', "Quote Contains Ol Best Bid No Ol Best Offer Change"),

    /**
     * Quote Contains Ol Best Bid Quote Contains Ol Best Offer
     */
    QUOTE_CONTAINS_OL_BEST_BID_QUOTE_CONTAINS_OL_BEST_OFFER('F', "Quote Contains Ol Best Bid Quote Contains Ol Best Offer"),

    /**
     * Quote Contains Ol Best Bid Ol Best Offer Appendage
     */
    QUOTE_CONTAINS_OL_BEST_BID_OL_BEST_OFFER_APPENDAGE('G', "Quote Contains Ol Best Bid Ol Best Offer Appendage"),

    /**
     * Quote Contains Ol Best Bid No Ol Best Offer
     */
    QUOTE_CONTAINS_OL_BEST_BID_NO_OL_BEST_OFFER('H', "Quote Contains Ol Best Bid No Ol Best Offer"),

    /**
     * No Ol Best Bid No Ol Best Offer Change
     */
    NO_OL_BEST_BID_NO_OL_BEST_OFFER_CHANGE('I', "No Ol Best Bid No Ol Best Offer Change"),

    /**
     * No Ol Best Bid Quote Contains Ol Best Offer
     */
    NO_OL_BEST_BID_QUOTE_CONTAINS_OL_BEST_OFFER('J', "No Ol Best Bid Quote Contains Ol Best Offer"),

    /**
     * No Ol Best Bid Ol Best Offer Appendage
     */
    NO_OL_BEST_BID_OL_BEST_OFFER_APPENDAGE('K', "No Ol Best Bid Ol Best Offer Appendage"),

    /**
     * No Ol Best Bid No Ol Best Offer
     */
    NO_OL_BEST_BID_NO_OL_BEST_OFFER('L', "No Ol Best Bid No Ol Best Offer"),

    /**
     * Ol Best Bid Appendage No Ol Best Offer Change
     */
    OL_BEST_BID_APPENDAGE_NO_OL_BEST_OFFER_CHANGE('M', "Ol Best Bid Appendage No Ol Best Offer Change"),

    /**
     * Ol Best Bid Appendage Quote Contains Ol Best Offer
     */
    OL_BEST_BID_APPENDAGE_QUOTE_CONTAINS_OL_BEST_OFFER('N', "Ol Best Bid Appendage Quote Contains Ol Best Offer"),

    /**
     * Ol Best Bid Appendage Ol Best Offer Appendage
     */
    OL_BEST_BID_APPENDAGE_OL_BEST_OFFER_APPENDAGE('O', "Ol Best Bid Appendage Ol Best Offer Appendage"),

    /**
     * Ol Best Bid Appendage No Ol Best Offer
     */
    OL_BEST_BID_APPENDAGE_NO_OL_BEST_OFFER('P', "Ol Best Bid Appendage No Ol Best Offer");

    private final char wire;

    private final String description;

    BoloIndicator(char wire, String description) {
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
    public static Optional<BoloIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(NO_OL_BEST_BID_CHANGE_NO_OL_BEST_OFFER_CHANGE);
            case 'B' -> Optional.of(NO_OL_BEST_BID_CHANGE_QUOTE_CONTAINS_OL_BEST_OFFER);
            case 'C' -> Optional.of(NO_OL_BEST_BID_CHANGE_OL_BEST_OFFER_APPENDAGE);
            case 'D' -> Optional.of(NO_OL_BEST_BID_CHANGE_NO_OL_BEST_OFFER);
            case 'E' -> Optional.of(QUOTE_CONTAINS_OL_BEST_BID_NO_OL_BEST_OFFER_CHANGE);
            case 'F' -> Optional.of(QUOTE_CONTAINS_OL_BEST_BID_QUOTE_CONTAINS_OL_BEST_OFFER);
            case 'G' -> Optional.of(QUOTE_CONTAINS_OL_BEST_BID_OL_BEST_OFFER_APPENDAGE);
            case 'H' -> Optional.of(QUOTE_CONTAINS_OL_BEST_BID_NO_OL_BEST_OFFER);
            case 'I' -> Optional.of(NO_OL_BEST_BID_NO_OL_BEST_OFFER_CHANGE);
            case 'J' -> Optional.of(NO_OL_BEST_BID_QUOTE_CONTAINS_OL_BEST_OFFER);
            case 'K' -> Optional.of(NO_OL_BEST_BID_OL_BEST_OFFER_APPENDAGE);
            case 'L' -> Optional.of(NO_OL_BEST_BID_NO_OL_BEST_OFFER);
            case 'M' -> Optional.of(OL_BEST_BID_APPENDAGE_NO_OL_BEST_OFFER_CHANGE);
            case 'N' -> Optional.of(OL_BEST_BID_APPENDAGE_QUOTE_CONTAINS_OL_BEST_OFFER);
            case 'O' -> Optional.of(OL_BEST_BID_APPENDAGE_OL_BEST_OFFER_APPENDAGE);
            case 'P' -> Optional.of(OL_BEST_BID_APPENDAGE_NO_OL_BEST_OFFER);
            default -> Optional.empty();
        };
    }
}
