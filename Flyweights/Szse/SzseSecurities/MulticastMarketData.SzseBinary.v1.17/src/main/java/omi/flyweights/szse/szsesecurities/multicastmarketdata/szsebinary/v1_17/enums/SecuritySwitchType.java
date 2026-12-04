package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

/**
 * Type of switch
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SecuritySwitchType {

    /**
     * Applicable to the underlying security of margin buy
     */
    MARGIN_BUY(1),

    /**
     * Applicable to the underlying security of short selling
     */
    SHORT_SELL(2),

    /**
     * Applicable to ETF, LOF and other open-ended funds; cash subscription for gold ETFs
     */
    FUND_SUBSCRIPTION(3),

    /**
     * Applicable to ETF, LOF and other open-ended funds; cash redemption for gold ETFs
     */
    FUND_REDEMPTION(4),

    /**
     * Applicable to subscription code for online issuance and to infrastructure funds in the Non-Targeted Additional Offering period
     */
    ISSUE_SUBSCRIPTION(5),

    /**
     * Applicable to convertible bonds and preferred stocks in conversion resale, and to exchangeable private bonds and exchangeable corporate bonds in exchange period
     */
    CONVERSION(6),

    /**
     * Applicable to enterprise bonds, corporate bonds, convertible bonds, private bonds, exchangeable private bonds, subordinated debts, ABS, preferred stocks, security firm short-term bonds and exchangeable corporate bonds in conversion resale
     */
    RESALE(7),

    /**
     * Applicable to warrant or options in exercise period
     */
    WARRANT_EXERCISE(8),

    /**
     * Applicable to derivatives like options
     */
    BUY_OPEN(10),

    /**
     * Applicable to derivatives like options
     */
    SELL_OPEN(11),

    /**
     * Applicable to gold ETF
     */
    SUBSCRIPTION_OF_GOLD_ETF_IN_PHYSICAL(12),

    /**
     * Applicable to gold ETF
     */
    REDEMPTION_OF_GOLD_ETF_IN_PHYSICAL(13),

    /**
     * Applicable to equities in tender offer
     */
    PRE_ACCEPTED_TENDER_OFFER(14),

    /**
     * Applicable to equities in tender offer
     */
    CANCELLATION_OF_TENDER_OFFER(15),

    /**
     * Applicable to Pledge-style Repo securities
     */
    PLEDGE(20),

    /**
     * Applicable to Pledge-style Repo securities
     */
    RELEASE_OF_PLEDGE(21),

    /**
     * Applicable to preferred stocks
     */
    VOTING_RIGHTS(22),

    /**
     * Applicable to securities allowed for equity pledge-style repo business
     */
    EQUITY_PLEDGE_STYLE_REPO(23),

    /**
     * Applicable to derivatives like options
     */
    COVERED_OPENNING(26),

    /**
     * Applicable to securities supported for market-maker quotation, like options
     */
    MARKET_MAKER_QUOTATION(27),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ROUND_LOT_BUY_OF_ELIGIBLE_HK_STOCKS(28),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ROUND_LOT_SELL_OF_ELIGIBLE_HK_STOCKS(29),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ODD_LOT_BUY_OF_ELIGIBLE_HK_STOCKS(30),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ODD_LOT_SELL_OF_ELIGIBLE_HK_STOCKS(31),

    /**
     * Applicable to options transferring from ordinary to covered
     */
    OPTIONS_FROM_ORDINARY_TO_COVERED(32),

    /**
     * Applicable to options transferring from covered to ordinary
     */
    OPTIONS_FROM_COVERED_TO_ORDINARY(33),

    /**
     * Applicable to enterprise bonds, corporate bonds, private bonds, exchangeable private bonds, subordinated debts, ABS, security firm short-term bonds and exchangeable corporate bonds in resale cancellation period
     */
    RESALE_CANCELLATION(34),

    /**
     * Applicable to contractual order or non-contractual order of securities lending or borrowing
     */
    SECURITIES_LENDING(35),

    /**
     * Applicable to bonds and asset-backed securities in the put option and resale period
     */
    BOND_PUT_OPTION_AND_RESALE(36);

    private static final SecuritySwitchType[] VALUES = values();

    private final int wire;

    SecuritySwitchType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SecuritySwitchType get(int wire) {
        for (SecuritySwitchType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
