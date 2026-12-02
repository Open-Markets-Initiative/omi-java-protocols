package omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums;

/**
 * Contains the FINRA ADF provided FINRA Best Offer Quote Condition associated with the Best FINRA Offer Price that had the FINRA Best Offer
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinraBestOfferQuoteCondition {

    /**
     * Quote Condition Not Applicable
     */
    QUOTE_CONDITION_NOT_APPLICABLE(' '),

    /**
     * Slow Quote On Offer Side
     */
    SLOW_QUOTE_ON_OFFER_SIDE('A'),

    /**
     * Slow Quote On Bid Side
     */
    SLOW_QUOTE_ON_BID_SIDE('B'),

    /**
     * Closing
     */
    CLOSING('C'),

    /**
     * Slow Quote Due To Lrp Or Gap Quote On The Bid Side
     */
    SLOW_QUOTE_DUE_TO_LRP_OR_GAP_QUOTE_ON_THE_BID_SIDE('E'),

    /**
     * Slow Quote Due To Lrp Or Gap Quote On The Offer Side
     */
    SLOW_QUOTE_DUE_TO_LRP_OR_GAP_QUOTE_ON_THE_OFFER_SIDE('F'),

    /**
     * Slow Quote On The Bid And Offer Sides
     */
    SLOW_QUOTE_ON_THE_BID_AND_OFFER_SIDES('H'),

    /**
     * Closed Market Maker
     */
    CLOSED_MARKET_MAKER('L'),

    /**
     * Non Firm Quote
     */
    NON_FIRM_QUOTE('N'),

    /**
     * Opening Quote
     */
    OPENING_QUOTE('O'),

    /**
     * Regular Finra Open
     */
    REGULAR_FINRA_OPEN('R'),

    /**
     * Slow Quote Due To Liquidity Replenishment Point Or Gap Quote On Both The Bid And Offer Sides
     */
    SLOW_QUOTE_DUE_TO_LIQUIDITY_REPLENISHMENT_POINT_OR_GAP_QUOTE_ON_BOTH_THE_BID_AND_OFFER_SIDES('U'),

    /**
     * Slow Quote Due To Set Slow List On Both The Bid And Offer Sides
     */
    SLOW_QUOTE_DUE_TO_SET_SLOW_LIST_ON_BOTH_THE_BID_AND_OFFER_SIDES('W'),

    /**
     * On Demand Intra Day Auction
     */
    ON_DEMAND_INTRA_DAY_AUCTION('4');

    private static final FinraBestOfferQuoteCondition[] BY_WIRE = new FinraBestOfferQuoteCondition[256];

    static {
        for (FinraBestOfferQuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinraBestOfferQuoteCondition(char wire) {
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
    public static FinraBestOfferQuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
