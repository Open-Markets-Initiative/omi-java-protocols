package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums;

/**
 * NSX source code (A-Z). Supplied only when TradeIndicator = B.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeSource {

    /**
     * Autotrade
     */
    AUTOTRADE('A'),

    /**
     * Best Execution
     */
    BEST_EXECUTION('B'),

    /**
     * Off Market Automatic Crossing
     */
    OFF_MARKET_AUTOMATIC_CROSSING('C'),

    /**
     * Directed Reporting Or Off Market Trades Crossing
     */
    DIRECTED_REPORTING_OR_OFF_MARKET_TRADES_CROSSING('D'),

    /**
     * Special Crossing Less Than A Marketable Parcel
     */
    SPECIAL_CROSSING_LESS_THAN_A_MARKETABLE_PARCEL_CROSSING('E'),

    /**
     * Forward Delivery
     */
    FORWARD_DELIVERY('F'),

    /**
     * Approved Index Crossing
     */
    APPROVED_INDEX_CROSSING('I'),

    /**
     * Buy Back Sales
     */
    BUY_BACK_SALES('K'),

    /**
     * Marriage Crossing
     */
    MARRIAGE_CROSSING('M'),

    /**
     * Trades Including Crossings Outside Of Market Hours
     */
    TRADES_INCLUDING_CROSSINGS_OUTSIDE_OF_MARKET_HOURS('N'),

    /**
     * Foreign Residents Or Recognised Overseas Exchange
     */
    FOREIGN_RESIDENTS_OR_RECOGNISED_OVERSEAS_EXCHANGE('O'),

    /**
     * Block Special Crossing Or Loan Securities
     */
    BLOCK_SPECIAL_CROSSING_OR_LOAN_SECURITIES('P'),

    /**
     * Special Crossing Less Than A Marketable Parcel
     */
    SPECIAL_CROSSING_LESS_THAN_A_MARKETABLE_PARCEL('Q'),

    /**
     * Strategy
     */
    STRATEGY('R'),

    /**
     * Short Sales
     */
    SHORT_SALES('S'),

    /**
     * For Foreign To Foreign Securities
     */
    FOR_FOREIGN_TO_FOREIGN_SECURITIES('U'),

    /**
     * Book Value Switch Sales
     */
    BOOK_VALUE_SWITCH_SALES('V'),

    /**
     * Portfolio Special Crossing
     */
    PORTFOLIO_SPECIAL_CROSSING('X'),

    /**
     * Special
     */
    SPECIAL('Y'),

    /**
     * Special Crossing Underwriting Disposal Or Exchange Approval
     */
    SPECIAL_CROSSING_UNDERWRITING_DISPOSAL_OR_EXCHANGE_APPROVAL('Z');

    private static final TradeSource[] BY_WIRE = new TradeSource[256];

    static {
        for (TradeSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeSource(char wire) {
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
    public static TradeSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
