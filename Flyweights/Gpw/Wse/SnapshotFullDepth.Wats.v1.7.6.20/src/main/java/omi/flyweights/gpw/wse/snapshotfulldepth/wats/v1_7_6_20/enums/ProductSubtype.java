package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Subtype of the product
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProductSubtype {

    /**
     * Share
     */
    SHARE((short) 1),

    /**
     * Allotment Right
     */
    ALLOTMENT_RIGHT((short) 2),

    /**
     * Subscription Right
     */
    SUBSCRIPTION_RIGHT((short) 3),

    /**
     * Tender Offer
     */
    TENDER_OFFER((short) 4),

    /**
     * Issue Right
     */
    ISSUE_RIGHT((short) 5),

    /**
     * Subscription Warrant
     */
    SUBSCRIPTION_WARRANT((short) 6),

    /**
     * Bank Securities
     */
    BANK_SECURITIES((short) 7),

    /**
     * Bond
     */
    BOND((short) 8),

    /**
     * Treasury Bond
     */
    TREASURY_BOND((short) 9),

    /**
     * Bond issued by a government institution
     */
    AGENCY_BOND((short) 10),

    /**
     * Municipal Bond
     */
    MUNICIPAL_BOND((short) 11),

    /**
     * Corporate Bond - bank
     */
    CORPORATE_BANK_BOND((short) 12),

    /**
     * Corporate Bond - firm
     */
    CORPORATE_FIRM_BOND((short) 13),

    /**
     * Convertible Bond
     */
    CONVERTIBLE_BOND((short) 14),

    /**
     * Mortgage Bond
     */
    MORTGAGE_BOND((short) 15),

    /**
     * Mortgage Backed Bond
     */
    MORTGAGE_BACKED_BOND((short) 16),

    /**
     * Public Mortgage Bond
     */
    PUBLIC_MORTGAGE_BOND((short) 17),

    /**
     * Bill
     */
    BILL((short) 18),

    /**
     * Treasury Bill
     */
    TREASURY_BILL((short) 19),

    /**
     * Commercial Bill
     */
    COMMERCIAL_BILL((short) 20),

    /**
     * ETF - Exchange Traded Fund
     */
    EXCHANGE_TRADED_FUND((short) 21),

    /**
     * ETN - Exchange Traded Note
     */
    EXCHANGE_TRADED_NOTE((short) 22),

    /**
     * ETC - Exchange Traded Commodity
     */
    EXCHANGE_TRADED_COMMODITY((short) 23),

    /**
     * Investment Certificate
     */
    INVESTMENT_CERTIFICATE((short) 24),

    /**
     * Index Futures
     */
    INDEX_FUTURES((short) 25),

    /**
     * Stock Futures
     */
    STOCK_FUTURES((short) 26),

    /**
     * Currency Futures
     */
    CURRENCY_FUTURES((short) 27),

    /**
     * Bond Futures
     */
    BOND_FUTURES((short) 28),

    /**
     * Interest Rate Futures
     */
    INTEREST_RATE_FUTURES((short) 29),

    /**
     * Index Options
     */
    INDEX_OPTIONS((short) 30),

    /**
     * Stock Options
     */
    STOCK_OPTIONS((short) 31),

    /**
     * Option warrants
     */
    OPTION_WARRANTS((short) 32),

    /**
     * Factor certificates
     */
    FACTOR_CERTIFICATES((short) 33),

    /**
     * Turbo certificates
     */
    TURBO_CERTIFICATES((short) 34),

    /**
     * Capital protection certificates
     */
    CAPITAL_PROTECTION_CERTIFICATES((short) 35),

    /**
     * Bonus certificates
     */
    BONUS_CERTIFICATES((short) 36),

    /**
     * Reverse convertible certificates
     */
    REVERSE_CONVERTIBLE_CERTIFICATES((short) 37),

    /**
     * Express certificates
     */
    EXPRESS_CERTIFICATES((short) 38),

    /**
     * Discount certificates
     */
    DISCOUNT_CERTIFICATES((short) 39),

    /**
     * Index/tracker certificates
     */
    INDEX_TRACKER_CERTIFICATES((short) 40),

    /**
     * Other investment certificates (non leveraged)
     */
    OTHER_INVESTMENT_CERTIFICATES((short) 41),

    /**
     * Structured notes
     */
    STRUCTURED_NOTES((short) 42),

    /**
     * Reference rate
     */
    REFERENCE_RATE((short) 43),

    /**
     * Interest rate
     */
    INTEREST_RATE((short) 44),

    /**
     * Exchange rate
     */
    EXCHANGE_RATE((short) 45),

    /**
     * Price index
     */
    PRICE_INDEX((short) 46),

    /**
     * Total return index
     */
    TOTAL_RETURN_INDEX((short) 47),

    /**
     * Sector price index
     */
    SECTOR_PRICE_INDEX((short) 48),

    /**
     * Sector total return index
     */
    SECTOR_TOTAL_RETURN_INDEX((short) 49),

    /**
     * Dividend index
     */
    DIVIDEND_INDEX((short) 50),

    /**
     * Strategy price index
     */
    STRATEGY_PRICE_INDEX((short) 51),

    /**
     * Strategy total return index
     */
    STRATEGY_TOTAL_RETURN_INDEX((short) 52),

    /**
     * Commodity index
     */
    COMMODITY_INDEX((short) 53),

    /**
     * Bond total return index
     */
    BOND_TOTAL_RETURN_INDEX((short) 54),

    /**
     * Supranational Bond
     */
    SUPRANATIONAL_BOND((short) 55),

    /**
     * Warrant with Knock Out
     */
    WARRANT_WITH_KNOCK_OUT((short) 56);

    private static final ProductSubtype[] BY_WIRE = new ProductSubtype[256];

    static {
        for (ProductSubtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ProductSubtype(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ProductSubtype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
