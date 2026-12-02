package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_11.enums;

/**
 * Type of negotiated trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Standard Trade
     */
    STANDARD_TRADE('1'),

    /**
     * Non Standard Settlement
     */
    NON_STANDARD_SETTLEMENT('2'),

    /**
     * Exchange Granted Trade
     */
    EXCHANGE_GRANTED_TRADE('3'),

    /**
     * Portfolio Trade
     */
    PORTFOLIO_TRADE('5'),

    /**
     * Volume Weighted Average Price Trade
     */
    VOLUME_WEIGHTED_AVERAGE_PRICE_TRADE('6'),

    /**
     * Pre Opening Trade
     */
    PRE_OPENING_TRADE('8'),

    /**
     * Standard Routed Trade
     */
    STANDARD_ROUTED_TRADE('D'),

    /**
     * Standard Routed Dark Trade
     */
    STANDARD_ROUTED_DARK_TRADE('E'),

    /**
     * Standard Dark Trade
     */
    STANDARD_DARK_TRADE('F'),

    /**
     * Standard Auction On Demand Trade
     */
    STANDARD_AUCTION_ON_DEMAND_TRADE('G'),

    /**
     * Standard Trade At Closing Trade
     */
    STANDARD_TRADE_AT_CLOSING_TRADE('H'),

    /**
     * Contingent Trade
     */
    CONTINGENT_TRADE('I'),

    /**
     * Non Price Forming Trade
     */
    NON_PRICE_FORMING_TRADE('N'),

    /**
     * Auction Volume Discovery
     */
    AUCTION_VOLUME_DISCOVERY('V'),

    /**
     * Otc Standard Trade
     */
    OTC_STANDARD_TRADE('9'),

    /**
     * Otc Non Standard Trade
     */
    OTC_NON_STANDARD_TRADE('A'),

    /**
     * Si Standard Trade
     */
    SI_STANDARD_TRADE('B'),

    /**
     * Si Non Standard Trade
     */
    SI_NON_STANDARD_TRADE('C'),

    /**
     * Otc Loan Payment
     */
    OTC_LOAN_PAYMENT('O'),

    /**
     * Otc Primary Transaction
     */
    OTC_PRIMARY_TRANSACTION('P');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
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
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
