package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_3.enums;

/**
 * Market Code
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Market {

    /**
     * CESC Index Futures / Options
     */
    CESC_INDEX_FUTURES_OPTIONS(1),

    /**
     * Stock Futures
     */
    STOCK_FUTURES_MARKET_2(2),

    /**
     * Mini Hang Seng Index Futures / Options
     */
    MINI_HANG_SENG_INDEX_FUTURES_OPTIONS(16),

    /**
     * Weekly Stock Options
     */
    WEEKLY_STOCK_OPTIONS_MARKET_18(18),

    /**
     * Stock Options
     */
    STOCK_OPTIONS_MARKET_20(20),

    /**
     * HIBOR
     */
    HIBOR(24),

    /**
     * Dividend Futures
     */
    DIVIDEND_FUTURES(27),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng Index Futures
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES(32),

    /**
     * Hang Seng Index Futures / Options
     */
    HANG_SENG_INDEX_FUTURES_OPTIONS(34),

    /**
     * Flexible Hang Seng Index Options
     */
    FLEXIBLE_HANG_SENG_INDEX_OPTIONS(35),

    /**
     * Flexible Hang Seng China Enterprises Index Options
     */
    FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(37),

    /**
     * Hang Seng China Enterprises Index Futures / Options
     */
    HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS(38),

    /**
     * Weekly Hang Seng Index Options
     */
    WEEKLY_HANG_SENG_INDEX_OPTIONS(39),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES(40),

    /**
     * HSI Volatility Index Futures
     */
    HSI_VOLATILITY_INDEX_FUTURES(51),

    /**
     * Sector Index Futures
     */
    SECTOR_INDEX_FUTURES(60),

    /**
     * Renminbi Currency Futures / Options
     */
    RENMINBI_CURRENCY_FUTURES_OPTIONS(70),

    /**
     * Hang Seng Biotech Index Futures
     */
    HANG_SENG_BIOTECH_INDEX_FUTURES(80),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng TECH Index Futures Options
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_TECH_INDEX_FUTURES_OPTIONS(83),

    /**
     * Weekly Hang Seng TECH Index Options
     */
    WEEKLY_HANG_SENG_TECH_INDEX_OPTIONS(84),

    /**
     * Hang Seng TECH Index Futures &amp; Options &amp; Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures
     */
    HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES(86),

    /**
     * Weekly Hang Seng China Enterprises Index Options
     */
    WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(87),

    /**
     * MSCI AxJ Futures (NTR)
     */
    MSCI_AX_J_FUTURES_NTR(108),

    /**
     * Physically settled USD Silver Futures
     */
    PHYSICALLY_SETTLED_USD_SILVER_FUTURES(111),

    /**
     * Physically settled CNH Silver Futures
     */
    PHYSICALLY_SETTLED_CNH_SILVER_FUTURES(112),

    /**
     * Physically Settled CNH Gold Futures
     */
    PHYSICALLY_SETTLED_CNH_GOLD_FUTURES(115),

    /**
     * Physically Settled USD Gold Futures
     */
    PHYSICALLY_SETTLED_USD_GOLD_FUTURES(116),

    /**
     * 5-Year China Government Bond Futures
     */
    CHINA_5_YEAR_GOVERNMENT_BOND_FUTURES(117),

    /**
     * USD Base and Ferrous Futures
     */
    USD_BASE_AND_FERROUS_FUTURES(118),

    /**
     * CNH London Metal Mini Futures
     */
    CNH_LONDON_METAL_MINI_FUTURES(120),

    /**
     * Cash-Settled RMB Currency Futures
     */
    CASH_SETTLED_RMB_CURRENCY_FUTURES(122),

    /**
     * Cash-Settled CNHUSD Futures
     */
    CASH_SETTLED_CNHUSD_FUTURES(125),

    /**
     * Stock Futures
     */
    STOCK_FUTURES_MARKET_141(141),

    /**
     * Stock Options
     */
    STOCK_OPTIONS_MARKET_143(143),

    /**
     * Weekly Stock Options
     */
    WEEKLY_STOCK_OPTIONS_MARKET_145(145),

    /**
     * MSCI China A 50 Connect Index Futures
     */
    MSCI_CHINA_A50_CONNECT_INDEX_FUTURES(153),

    /**
     * MSCI USD Index Futures (NTR)
     */
    MSCI_USD_INDEX_FUTURES_NTR(161),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163(163),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164(164),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166(166),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168(168),

    /**
     * MSCI SGD Index Futures (Price)
     */
    MSCI_SGD_INDEX_FUTURES_PRICE(170);

    private static final Market[] VALUES = values();

    private final int wire;

    Market(int wire) {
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
    public static Market get(int wire) {
        for (Market value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
