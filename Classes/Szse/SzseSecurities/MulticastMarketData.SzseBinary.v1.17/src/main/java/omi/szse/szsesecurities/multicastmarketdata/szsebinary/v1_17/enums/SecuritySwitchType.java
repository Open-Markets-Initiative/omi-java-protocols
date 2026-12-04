package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Type of switch
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SecuritySwitchType {

    /**
     * Applicable to the underlying security of margin buy
     */
    MARGIN_BUY(1, "Applicable to the underlying security of margin buy"),

    /**
     * Applicable to the underlying security of short selling
     */
    SHORT_SELL(2, "Applicable to the underlying security of short selling"),

    /**
     * Applicable to ETF, LOF and other open-ended funds; cash subscription for gold ETFs
     */
    FUND_SUBSCRIPTION(3, "Applicable to ETF, LOF and other open-ended funds; cash subscription for gold ETFs"),

    /**
     * Applicable to ETF, LOF and other open-ended funds; cash redemption for gold ETFs
     */
    FUND_REDEMPTION(4, "Applicable to ETF, LOF and other open-ended funds; cash redemption for gold ETFs"),

    /**
     * Applicable to subscription code for online issuance and to infrastructure funds in the Non-Targeted Additional Offering period
     */
    ISSUE_SUBSCRIPTION(5, "Applicable to subscription code for online issuance and to infrastructure funds in the Non-Targeted Additional Offering period"),

    /**
     * Applicable to convertible bonds and preferred stocks in conversion resale, and to exchangeable private bonds and exchangeable corporate bonds in exchange period
     */
    CONVERSION(6, "Applicable to convertible bonds and preferred stocks in conversion resale, and to exchangeable private bonds and exchangeable corporate bonds in exchange period"),

    /**
     * Applicable to enterprise bonds, corporate bonds, convertible bonds, private bonds, exchangeable private bonds, subordinated debts, ABS, preferred stocks, security firm short-term bonds and exchangeable corporate bonds in conversion resale
     */
    RESALE(7, "Applicable to enterprise bonds, corporate bonds, convertible bonds, private bonds, exchangeable private bonds, subordinated debts, ABS, preferred stocks, security firm short-term bonds and exchangeable corporate bonds in conversion resale"),

    /**
     * Applicable to warrant or options in exercise period
     */
    WARRANT_EXERCISE(8, "Applicable to warrant or options in exercise period"),

    /**
     * Applicable to derivatives like options
     */
    BUY_OPEN(10, "Applicable to derivatives like options"),

    /**
     * Applicable to derivatives like options
     */
    SELL_OPEN(11, "Applicable to derivatives like options"),

    /**
     * Applicable to gold ETF
     */
    SUBSCRIPTION_OF_GOLD_ETF_IN_PHYSICAL(12, "Applicable to gold ETF"),

    /**
     * Applicable to gold ETF
     */
    REDEMPTION_OF_GOLD_ETF_IN_PHYSICAL(13, "Applicable to gold ETF"),

    /**
     * Applicable to equities in tender offer
     */
    PRE_ACCEPTED_TENDER_OFFER(14, "Applicable to equities in tender offer"),

    /**
     * Applicable to equities in tender offer
     */
    CANCELLATION_OF_TENDER_OFFER(15, "Applicable to equities in tender offer"),

    /**
     * Applicable to Pledge-style Repo securities
     */
    PLEDGE(20, "Applicable to Pledge-style Repo securities"),

    /**
     * Applicable to Pledge-style Repo securities
     */
    RELEASE_OF_PLEDGE(21, "Applicable to Pledge-style Repo securities"),

    /**
     * Applicable to preferred stocks
     */
    VOTING_RIGHTS(22, "Applicable to preferred stocks"),

    /**
     * Applicable to securities allowed for equity pledge-style repo business
     */
    EQUITY_PLEDGE_STYLE_REPO(23, "Applicable to securities allowed for equity pledge-style repo business"),

    /**
     * Applicable to derivatives like options
     */
    COVERED_OPENNING(26, "Applicable to derivatives like options"),

    /**
     * Applicable to securities supported for market-maker quotation, like options
     */
    MARKET_MAKER_QUOTATION(27, "Applicable to securities supported for market-maker quotation, like options"),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ROUND_LOT_BUY_OF_ELIGIBLE_HK_STOCKS(28, "Applicable to southbound eligible stocks under HK Stock Connect"),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ROUND_LOT_SELL_OF_ELIGIBLE_HK_STOCKS(29, "Applicable to southbound eligible stocks under HK Stock Connect"),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ODD_LOT_BUY_OF_ELIGIBLE_HK_STOCKS(30, "Applicable to southbound eligible stocks under HK Stock Connect"),

    /**
     * Applicable to southbound eligible stocks under HK Stock Connect
     */
    ODD_LOT_SELL_OF_ELIGIBLE_HK_STOCKS(31, "Applicable to southbound eligible stocks under HK Stock Connect"),

    /**
     * Applicable to options transferring from ordinary to covered
     */
    OPTIONS_FROM_ORDINARY_TO_COVERED(32, "Applicable to options transferring from ordinary to covered"),

    /**
     * Applicable to options transferring from covered to ordinary
     */
    OPTIONS_FROM_COVERED_TO_ORDINARY(33, "Applicable to options transferring from covered to ordinary"),

    /**
     * Applicable to enterprise bonds, corporate bonds, private bonds, exchangeable private bonds, subordinated debts, ABS, security firm short-term bonds and exchangeable corporate bonds in resale cancellation period
     */
    RESALE_CANCELLATION(34, "Applicable to enterprise bonds, corporate bonds, private bonds, exchangeable private bonds, subordinated debts, ABS, security firm short-term bonds and exchangeable corporate bonds in resale cancellation period"),

    /**
     * Applicable to contractual order or non-contractual order of securities lending or borrowing
     */
    SECURITIES_LENDING(35, "Applicable to contractual order or non-contractual order of securities lending or borrowing"),

    /**
     * Applicable to bonds and asset-backed securities in the put option and resale period
     */
    BOND_PUT_OPTION_AND_RESALE(36, "Applicable to bonds and asset-backed securities in the put option and resale period");

    private final int wire;

    private final String description;

    SecuritySwitchType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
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
    public static Optional<SecuritySwitchType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(MARGIN_BUY);
            case 2 -> Optional.of(SHORT_SELL);
            case 3 -> Optional.of(FUND_SUBSCRIPTION);
            case 4 -> Optional.of(FUND_REDEMPTION);
            case 5 -> Optional.of(ISSUE_SUBSCRIPTION);
            case 6 -> Optional.of(CONVERSION);
            case 7 -> Optional.of(RESALE);
            case 8 -> Optional.of(WARRANT_EXERCISE);
            case 10 -> Optional.of(BUY_OPEN);
            case 11 -> Optional.of(SELL_OPEN);
            case 12 -> Optional.of(SUBSCRIPTION_OF_GOLD_ETF_IN_PHYSICAL);
            case 13 -> Optional.of(REDEMPTION_OF_GOLD_ETF_IN_PHYSICAL);
            case 14 -> Optional.of(PRE_ACCEPTED_TENDER_OFFER);
            case 15 -> Optional.of(CANCELLATION_OF_TENDER_OFFER);
            case 20 -> Optional.of(PLEDGE);
            case 21 -> Optional.of(RELEASE_OF_PLEDGE);
            case 22 -> Optional.of(VOTING_RIGHTS);
            case 23 -> Optional.of(EQUITY_PLEDGE_STYLE_REPO);
            case 26 -> Optional.of(COVERED_OPENNING);
            case 27 -> Optional.of(MARKET_MAKER_QUOTATION);
            case 28 -> Optional.of(ROUND_LOT_BUY_OF_ELIGIBLE_HK_STOCKS);
            case 29 -> Optional.of(ROUND_LOT_SELL_OF_ELIGIBLE_HK_STOCKS);
            case 30 -> Optional.of(ODD_LOT_BUY_OF_ELIGIBLE_HK_STOCKS);
            case 31 -> Optional.of(ODD_LOT_SELL_OF_ELIGIBLE_HK_STOCKS);
            case 32 -> Optional.of(OPTIONS_FROM_ORDINARY_TO_COVERED);
            case 33 -> Optional.of(OPTIONS_FROM_COVERED_TO_ORDINARY);
            case 34 -> Optional.of(RESALE_CANCELLATION);
            case 35 -> Optional.of(SECURITIES_LENDING);
            case 36 -> Optional.of(BOND_PUT_OPTION_AND_RESALE);
            default -> Optional.empty();
        };
    }
}
