package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Denotes the sale condition associated with a trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition {

    /**
     * Regular Sale
     */
    REGULAR_SALE(' '),

    /**
     * Average Price Trade
     */
    AVERAGE_PRICE_TRADE('B'),

    /**
     * Cash Trade Same Day Clearing
     */
    CASH_TRADE_SAME_DAY_CLEARING('C'),

    /**
     * Automatic Execution
     */
    AUTOMATIC_EXECUTION('E'),

    /**
     * Inter Market Sweep Order
     */
    INTER_MARKET_SWEEP_ORDER('F'),

    /**
     * Price Variation Trade
     */
    PRICE_VARIATION_TRADE('H'),

    /**
     * Odd Lot Trade
     */
    ODD_LOT_TRADE('I'),

    /**
     * Rule 127 Nyse Only Or Rule 155 Nyse American Only
     */
    RULE_127_NYSE_ONLY_OR_RULE_155_NYSE_AMERICAN_ONLY('K'),

    /**
     * Sold Last Late Reporting
     */
    SOLD_LAST_LATE_REPORTING('L'),

    /**
     * Market Center Official Close
     */
    MARKET_CENTER_OFFICIAL_CLOSE('M'),

    /**
     * Reserved N
     */
    RESERVED_N('N'),

    /**
     * Market Center Opening Trade
     */
    MARKET_CENTER_OPENING_TRADE('O'),

    /**
     * Prior Reference Price
     */
    PRIOR_REFERENCE_PRICE('P'),

    /**
     * Market Center Official Open
     */
    MARKET_CENTER_OFFICIAL_OPEN('Q'),

    /**
     * Seller
     */
    SELLER('R'),

    /**
     * Extended Hours Trade
     */
    EXTENDED_HOURS_TRADE('T'),

    /**
     * Extended Hours Sold Out Of Sequence
     */
    EXTENDED_HOURS_SOLD_OUT_OF_SEQUENCE('U'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('V'),

    /**
     * Cross Periodic Auction Trade
     */
    CROSS_PERIODIC_AUCTION_TRADE('X'),

    /**
     * Sold Out Of Sequence
     */
    SOLD_OUT_OF_SEQUENCE('Z'),

    /**
     * Derivatively Priced
     */
    DERIVATIVELY_PRICED('4'),

    /**
     * Market Center Reopening Trade
     */
    MARKET_CENTER_REOPENING_TRADE('5'),

    /**
     * Market Center Closing Trade
     */
    MARKET_CENTER_CLOSING_TRADE('6'),

    /**
     * Qualified Contingent Trade
     */
    QUALIFIED_CONTINGENT_TRADE('7'),

    /**
     * Reserved 8
     */
    RESERVED_8('8'),

    /**
     * Corrected Consolidated Close Price As Per Listing Market
     */
    CORRECTED_CONSOLIDATED_CLOSE_PRICE_AS_PER_LISTING_MARKET('9');

    private static final SaleCondition[] BY_WIRE = new SaleCondition[256];

    static {
        for (SaleCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleCondition(char wire) {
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
    public static SaleCondition get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
