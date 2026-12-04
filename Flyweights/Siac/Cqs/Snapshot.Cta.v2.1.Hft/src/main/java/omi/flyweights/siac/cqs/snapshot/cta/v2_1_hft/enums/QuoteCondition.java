package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Denotes a particular condition applicable to the quote, used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteCondition {

    /**
     * Quote Condition Not Applicable
     */
    QUOTE_CONDITION_NOT_APPLICABLE(' '),

    /**
     * Eligible for BBO
     */
    SLOW_QUOTE_ON_OFFER_SIDE('A'),

    /**
     * Eligible for BBO
     */
    SLOW_QUOTE_ON_BID_SIDE('B'),

    /**
     * Not eligible for BBO
     */
    CLOSING('C'),

    /**
     * ONLY OFFER SIDE is eligible for BBO
     */
    SLOW_QUOTE_DUE_TO_LRP_OR_GAP_QUOTE_ON_THE_BID_SIDE('E'),

    /**
     * ONLY BID SIDE is eligible for BBO
     */
    SLOW_QUOTE_DUE_TO_LRP_OR_GAP_QUOTE_ON_THE_OFFER_SIDE('F'),

    /**
     * Eligible for BBO
     */
    SLOW_QUOTE_ON_THE_BID_AND_OFFER_SIDES('H'),

    /**
     * Not eligible for BBO
     */
    CLOSED_MARKET_MAKER_FINRA('L'),

    /**
     * Not eligible for BBO
     */
    NON_FIRM_QUOTE('N'),

    /**
     * Eligible for BBO
     */
    OPENING_QUOTE('O'),

    /**
     * Eligible for BBO
     */
    REGULAR_FINRA_OPEN('R'),

    /**
     * Not eligible for BBO
     */
    SLOW_QUOTE_DUE_TO_LRP_OR_GAP_QUOTE_ON_BOTH_THE_BID_AND_OFFER_SIDES('U'),

    /**
     * Eligible for BBO
     */
    SLOW_QUOTE_DUE_TO_SET_SLOW_LIST_ON_BOTH_THE_BID_AND_OFFER_SIDES('W'),

    /**
     * Not eligible for BBO
     */
    ON_DEMAND_INTRA_DAY_AUCTION('4');

    private static final QuoteCondition[] BY_WIRE = new QuoteCondition[256];

    static {
        for (QuoteCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteCondition(char wire) {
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
    public static QuoteCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
