package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.enums;

/**
 * Market Code
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Market {

    /**
     * CESC Index Futures / Options (Non-SOM)
     */
    CESC_INDEX_FUTURES_OPTIONS(1),

    /**
     * Stock Futures (Non-SOM)
     */
    STOCK_FUTURES(2),

    /**
     * Three-Year Exchange Fund Note Futures (Non-SOM)
     */
    THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES(3),

    /**
     * Mini Hang Seng Index Futures / Options (Non-SOM)
     */
    MINI_HANG_SENG_INDEX_FUTURES_OPTIONS(16),

    /**
     * Stock Options (SOM)
     */
    STOCK_OPTIONS(20),

    /**
     * HIBOR (Non-SOM)
     */
    HIBOR(24),

    /**
     * Dividend Futures (Non-SOM)
     */
    DIVIDEND_FUTURES(27),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES(32),

    /**
     * Hang Seng Index Futures / Options (Non-SOM)
     */
    HANG_SENG_INDEX_FUTURES_OPTIONS(34),

    /**
     * Flexible Hang Seng Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_INDEX_OPTIONS(35),

    /**
     * Flexible Hang Seng China Enterprises Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(37),

    /**
     * Hang Seng China Enterprises Index Futures / Options (Non-SOM)
     */
    HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS(38),

    /**
     * Weekly Hang Seng Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_INDEX_OPTIONS(39),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES(40),

    /**
     * HSI Volatility Index Futures (Non-SOM)
     */
    HSI_VOLATILITY_INDEX_FUTURES(51),

    /**
     * Sector Index Futures (Non-SOM)
     */
    SECTOR_INDEX_FUTURES(60),

    /**
     * Renminbi Currency Futures / Options (Non-SOM)
     */
    RENMINBI_CURRENCY_FUTURES_OPTIONS(70),

    /**
     * Hang Seng TECH Index Futures &amp; Options &amp; Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures (Non-SOM)
     */
    HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES(86),

    /**
     * Weekly Hang Seng China Enterprises Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(87),

    /**
     * IBOVESPA Index Futures (Non-SOM)
     */
    IBOVESPA_INDEX_FUTURES(93),

    /**
     * S&amp;P BSE Sensex Index Futures (Non-SOM)
     */
    SP_BSE_SENSEX_INDEX_FUTURES(96),

    /**
     * FTSE/JSE Top 40 Index Futures (Non-SOM)
     */
    FTSEJSE_TOP_40_INDEX_FUTURES(99),

    /**
     * MICEX Index Futures (Non-SOM)
     */
    MICEX_INDEX_FUTURES(102),

    /**
     * MSCI AxJ Futures (NTR) (Non-SOM)
     */
    MSCI_AX_J_FUTURES_NTR(108),

    /**
     * Physically settled USD Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_SILVER_FUTURES(111),

    /**
     * Physically settled CNH Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_SILVER_FUTURES(112),

    /**
     * Physically Settled CNH Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_GOLD_FUTURES(115),

    /**
     * Physically Settled USD Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_GOLD_FUTURES(116),

    /**
     * MOF T-Bond Futures (Non-SOM)
     */
    MOF_T_BOND_FUTURES(117),

    /**
     * USD Base and Ferrous Futures (Non-SOM)
     */
    USD_BASE_AND_FERROUS_FUTURES(118),

    /**
     * CNH London Metal Mini Futures (Non-SOM)
     */
    CNH_LONDON_METAL_MINI_FUTURES(120),

    /**
     * Cash-Settled RMB Currency Futures (Non-SOM)
     */
    CASH_SETTLED_RMB_CURRENCY_FUTURES(122),

    /**
     * Cash-Settled CNHUSD Futures (Non-SOM)
     */
    CASH_SETTLED_CNHUSD_FUTURES(125),

    /**
     * MSCI China A 50 Connect Index Futures (Non-SOM)
     */
    MSCI_CHINA_A50_CONNECT_INDEX_FUTURES(153),

    /**
     * MSCI JPY Index Futures (Price &amp; NTR) (Non-SOM)
     */
    MSCI_JPY_INDEX_FUTURES_PRICE_NTR(160),

    /**
     * MSCI USD Index Futures (NTR) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_NTR(161),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163(163),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164(164),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166(166),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168(168),

    /**
     * MSCI SGD Index Futures (Price) (Non-SOM)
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
