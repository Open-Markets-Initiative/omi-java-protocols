package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v2_0.enums;

/**
 * Market Code
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum StatusMarket {

    /**
     * If Not Available
     */
    IF_NOT_AVAILABLE(0x0L),

    /**
     * CESC Index Futures / Options (Non-SOM)
     */
    CESC_INDEX_FUTURES_OPTIONS(0x1L),

    /**
     * Stock Futures (Non-SOM)
     */
    STOCK_FUTURES(0x2L),

    /**
     * Three-Year Exchange Fund Note Futures (Non-SOM)
     */
    THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES(0x3L),

    /**
     * Mini Hang Seng Index Futures / Options (Non-SOM)
     */
    MINI_HANG_SENG_INDEX_FUTURES_OPTIONS(0x10L),

    /**
     * Stock Options (SOM)
     */
    STOCK_OPTIONS(0x14L),

    /**
     * HIBOR (Non-SOM)
     */
    HIBOR(0x18L),

    /**
     * Dividend Futures (Non-SOM)
     */
    DIVIDEND_FUTURES(0x1BL),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES(0x20L),

    /**
     * Hang Seng Index Futures / Options (Non-SOM)
     */
    HANG_SENG_INDEX_FUTURES_OPTIONS(0x22L),

    /**
     * Flexible Hang Seng Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_INDEX_OPTIONS(0x23L),

    /**
     * Flexible Hang Seng China Enterprises Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(0x25L),

    /**
     * Hang Seng China Enterprises Index Futures / Options (Non-SOM)
     */
    HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS(0x26L),

    /**
     * Weekly Hang Seng Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_INDEX_OPTIONS(0x27L),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES(0x28L),

    /**
     * HSI Volatility Index Futures (Non-SOM)
     */
    HSI_VOLATILITY_INDEX_FUTURES(0x33L),

    /**
     * Sector Index Futures (Non-SOM)
     */
    SECTOR_INDEX_FUTURES(0x3CL),

    /**
     * Renminbi Currency Futures / Options (Non-SOM)
     */
    RENMINBI_CURRENCY_FUTURES_OPTIONS(0x46L),

    /**
     * Hang Seng TECH Index Futures &amp; Options &amp; Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures (Non-SOM)
     */
    HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES(0x56L),

    /**
     * Weekly Hang Seng China Enterprises Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(0x57L),

    /**
     * IBOVESPA Index Futures (Non-SOM)
     */
    IBOVESPA_INDEX_FUTURES(0x5DL),

    /**
     * S&amp;P BSE Sensex Index Futures (Non-SOM)
     */
    SP_BSE_SENSEX_INDEX_FUTURES(0x60L),

    /**
     * FTSE/JSE Top 40 Index Futures (Non-SOM)
     */
    FTSEJSE_TOP_40_INDEX_FUTURES(0x63L),

    /**
     * MICEX Index Futures (Non-SOM)
     */
    MICEX_INDEX_FUTURES(0x66L),

    /**
     * MSCI AxJ Futures (NTR) (Non-SOM)
     */
    MSCI_AX_J_FUTURES_NTR(0x6CL),

    /**
     * Physically settled USD Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_SILVER_FUTURES(0x6FL),

    /**
     * Physically settled CNH Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_SILVER_FUTURES(0x70L),

    /**
     * Physically Settled CNH Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_GOLD_FUTURES(0x73L),

    /**
     * Physically Settled USD Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_GOLD_FUTURES(0x74L),

    /**
     * MOF T-Bond Futures (Non-SOM)
     */
    MOF_T_BOND_FUTURES(0x75L),

    /**
     * USD Base and Ferrous Futures (Non-SOM)
     */
    USD_BASE_AND_FERROUS_FUTURES(0x76L),

    /**
     * CNH London Metal Mini Futures (Non-SOM)
     */
    CNH_LONDON_METAL_MINI_FUTURES(0x78L),

    /**
     * Cash-Settled RMB Currency Futures (Non-SOM)
     */
    CASH_SETTLED_RMB_CURRENCY_FUTURES(0x7AL),

    /**
     * Cash-Settled CNHUSD Futures (Non-SOM)
     */
    CASH_SETTLED_CNHUSD_FUTURES(0x7DL),

    /**
     * MSCI China A 50 Connect Index Futures (Non-SOM)
     */
    MSCI_CHINA_A50_CONNECT_INDEX_FUTURES(0x99L),

    /**
     * MSCI JPY Index Futures (Price &amp; NTR) (Non-SOM)
     */
    MSCI_JPY_INDEX_FUTURES_PRICE_NTR(0xA0L),

    /**
     * MSCI USD Index Futures (NTR) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_NTR(0xA1L),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163(0xA3L),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164(0xA4L),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166(0xA6L),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168(0xA8L),

    /**
     * MSCI SGD Index Futures (Price) (Non-SOM)
     */
    MSCI_SGD_INDEX_FUTURES_PRICE(0xAAL);

    private static final StatusMarket[] VALUES = values();

    private final long wire;

    StatusMarket(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static StatusMarket get(long wire) {
        for (StatusMarket value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
