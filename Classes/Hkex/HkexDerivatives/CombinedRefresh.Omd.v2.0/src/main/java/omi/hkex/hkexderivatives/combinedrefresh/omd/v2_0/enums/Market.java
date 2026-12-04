package omi.hkex.hkexderivatives.combinedrefresh.omd.v2_0.enums;

import java.util.Optional;

/**
 * Market Code
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Market {

    /**
     * CESC Index Futures / Options (Non-SOM)
     */
    CESC_INDEX_FUTURES_OPTIONS(1, "CESC Index Futures / Options (Non-SOM)"),

    /**
     * Stock Futures (Non-SOM)
     */
    STOCK_FUTURES(2, "Stock Futures (Non-SOM)"),

    /**
     * Three-Year Exchange Fund Note Futures (Non-SOM)
     */
    THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES(3, "Three-Year Exchange Fund Note Futures (Non-SOM)"),

    /**
     * Mini Hang Seng Index Futures / Options (Non-SOM)
     */
    MINI_HANG_SENG_INDEX_FUTURES_OPTIONS(16, "Mini Hang Seng Index Futures / Options (Non-SOM)"),

    /**
     * Stock Options (SOM)
     */
    STOCK_OPTIONS(20, "Stock Options (SOM)"),

    /**
     * HIBOR (Non-SOM)
     */
    HIBOR(24, "HIBOR (Non-SOM)"),

    /**
     * Dividend Futures (Non-SOM)
     */
    DIVIDEND_FUTURES(27, "Dividend Futures (Non-SOM)"),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES(32, "Physically Settled Options on Futures Contracts on Hang Seng Index Futures (Non-SOM)"),

    /**
     * Hang Seng Index Futures / Options (Non-SOM)
     */
    HANG_SENG_INDEX_FUTURES_OPTIONS(34, "Hang Seng Index Futures / Options (Non-SOM)"),

    /**
     * Flexible Hang Seng Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_INDEX_OPTIONS(35, "Flexible Hang Seng Index Options (Non-SOM)"),

    /**
     * Flexible Hang Seng China Enterprises Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(37, "Flexible Hang Seng China Enterprises Index Options (Non-SOM)"),

    /**
     * Hang Seng China Enterprises Index Futures / Options (Non-SOM)
     */
    HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS(38, "Hang Seng China Enterprises Index Futures / Options (Non-SOM)"),

    /**
     * Weekly Hang Seng Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_INDEX_OPTIONS(39, "Weekly Hang Seng Index Options (Non-SOM)"),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES(40, "Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures (Non-SOM)"),

    /**
     * HSI Volatility Index Futures (Non-SOM)
     */
    HSI_VOLATILITY_INDEX_FUTURES(51, "HSI Volatility Index Futures (Non-SOM)"),

    /**
     * Sector Index Futures (Non-SOM)
     */
    SECTOR_INDEX_FUTURES(60, "Sector Index Futures (Non-SOM)"),

    /**
     * Renminbi Currency Futures / Options (Non-SOM)
     */
    RENMINBI_CURRENCY_FUTURES_OPTIONS(70, "Renminbi Currency Futures / Options (Non-SOM)"),

    /**
     * Hang Seng TECH Index Futures &amp; Options &amp; Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures (Non-SOM)
     */
    HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES(86, "Hang Seng TECH Index Futures & Options & Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures (Non-SOM)"),

    /**
     * Weekly Hang Seng China Enterprises Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(87, "Weekly Hang Seng China Enterprises Index Options (Non-SOM)"),

    /**
     * IBOVESPA Index Futures (Non-SOM)
     */
    IBOVESPA_INDEX_FUTURES(93, "IBOVESPA Index Futures (Non-SOM)"),

    /**
     * S&amp;P BSE Sensex Index Futures (Non-SOM)
     */
    SP_BSE_SENSEX_INDEX_FUTURES(96, "S&P BSE Sensex Index Futures (Non-SOM)"),

    /**
     * FTSE/JSE Top 40 Index Futures (Non-SOM)
     */
    FTSEJSE_TOP_40_INDEX_FUTURES(99, "FTSE/JSE Top 40 Index Futures (Non-SOM)"),

    /**
     * MICEX Index Futures (Non-SOM)
     */
    MICEX_INDEX_FUTURES(102, "MICEX Index Futures (Non-SOM)"),

    /**
     * MSCI AxJ Futures (NTR) (Non-SOM)
     */
    MSCI_AX_J_FUTURES_NTR(108, "MSCI AxJ Futures (NTR) (Non-SOM)"),

    /**
     * Physically settled USD Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_SILVER_FUTURES(111, "Physically settled USD Silver Futures (Non-SOM)"),

    /**
     * Physically settled CNH Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_SILVER_FUTURES(112, "Physically settled CNH Silver Futures (Non-SOM)"),

    /**
     * Physically Settled CNH Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_GOLD_FUTURES(115, "Physically Settled CNH Gold Futures (Non-SOM)"),

    /**
     * Physically Settled USD Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_GOLD_FUTURES(116, "Physically Settled USD Gold Futures (Non-SOM)"),

    /**
     * MOF T-Bond Futures (Non-SOM)
     */
    MOF_T_BOND_FUTURES(117, "MOF T-Bond Futures (Non-SOM)"),

    /**
     * USD Base and Ferrous Futures (Non-SOM)
     */
    USD_BASE_AND_FERROUS_FUTURES(118, "USD Base and Ferrous Futures (Non-SOM)"),

    /**
     * CNH London Metal Mini Futures (Non-SOM)
     */
    CNH_LONDON_METAL_MINI_FUTURES(120, "CNH London Metal Mini Futures (Non-SOM)"),

    /**
     * Cash-Settled RMB Currency Futures (Non-SOM)
     */
    CASH_SETTLED_RMB_CURRENCY_FUTURES(122, "Cash-Settled RMB Currency Futures (Non-SOM)"),

    /**
     * Cash-Settled CNHUSD Futures (Non-SOM)
     */
    CASH_SETTLED_CNHUSD_FUTURES(125, "Cash-Settled CNHUSD Futures (Non-SOM)"),

    /**
     * MSCI China A 50 Connect Index Futures (Non-SOM)
     */
    MSCI_CHINA_A50_CONNECT_INDEX_FUTURES(153, "MSCI China A 50 Connect Index Futures (Non-SOM)"),

    /**
     * MSCI JPY Index Futures (Price &amp; NTR) (Non-SOM)
     */
    MSCI_JPY_INDEX_FUTURES_PRICE_NTR(160, "MSCI JPY Index Futures (Price & NTR) (Non-SOM)"),

    /**
     * MSCI USD Index Futures (NTR) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_NTR(161, "MSCI USD Index Futures (NTR) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163(163, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164(164, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166(166, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168(168, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI SGD Index Futures (Price) (Non-SOM)
     */
    MSCI_SGD_INDEX_FUTURES_PRICE(170, "MSCI SGD Index Futures (Price) (Non-SOM)");

    private final int wire;

    private final String description;

    Market(int wire, String description) {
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
    public static Optional<Market> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(CESC_INDEX_FUTURES_OPTIONS);
            case 2 -> Optional.of(STOCK_FUTURES);
            case 3 -> Optional.of(THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES);
            case 16 -> Optional.of(MINI_HANG_SENG_INDEX_FUTURES_OPTIONS);
            case 20 -> Optional.of(STOCK_OPTIONS);
            case 24 -> Optional.of(HIBOR);
            case 27 -> Optional.of(DIVIDEND_FUTURES);
            case 32 -> Optional.of(PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES);
            case 34 -> Optional.of(HANG_SENG_INDEX_FUTURES_OPTIONS);
            case 35 -> Optional.of(FLEXIBLE_HANG_SENG_INDEX_OPTIONS);
            case 37 -> Optional.of(FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS);
            case 38 -> Optional.of(HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS);
            case 39 -> Optional.of(WEEKLY_HANG_SENG_INDEX_OPTIONS);
            case 40 -> Optional.of(PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES);
            case 51 -> Optional.of(HSI_VOLATILITY_INDEX_FUTURES);
            case 60 -> Optional.of(SECTOR_INDEX_FUTURES);
            case 70 -> Optional.of(RENMINBI_CURRENCY_FUTURES_OPTIONS);
            case 86 -> Optional.of(HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES);
            case 87 -> Optional.of(WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS);
            case 93 -> Optional.of(IBOVESPA_INDEX_FUTURES);
            case 96 -> Optional.of(SP_BSE_SENSEX_INDEX_FUTURES);
            case 99 -> Optional.of(FTSEJSE_TOP_40_INDEX_FUTURES);
            case 102 -> Optional.of(MICEX_INDEX_FUTURES);
            case 108 -> Optional.of(MSCI_AX_J_FUTURES_NTR);
            case 111 -> Optional.of(PHYSICALLY_SETTLED_USD_SILVER_FUTURES);
            case 112 -> Optional.of(PHYSICALLY_SETTLED_CNH_SILVER_FUTURES);
            case 115 -> Optional.of(PHYSICALLY_SETTLED_CNH_GOLD_FUTURES);
            case 116 -> Optional.of(PHYSICALLY_SETTLED_USD_GOLD_FUTURES);
            case 117 -> Optional.of(MOF_T_BOND_FUTURES);
            case 118 -> Optional.of(USD_BASE_AND_FERROUS_FUTURES);
            case 120 -> Optional.of(CNH_LONDON_METAL_MINI_FUTURES);
            case 122 -> Optional.of(CASH_SETTLED_RMB_CURRENCY_FUTURES);
            case 125 -> Optional.of(CASH_SETTLED_CNHUSD_FUTURES);
            case 153 -> Optional.of(MSCI_CHINA_A50_CONNECT_INDEX_FUTURES);
            case 160 -> Optional.of(MSCI_JPY_INDEX_FUTURES_PRICE_NTR);
            case 161 -> Optional.of(MSCI_USD_INDEX_FUTURES_NTR);
            case 163 -> Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163);
            case 164 -> Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164);
            case 166 -> Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166);
            case 168 -> Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168);
            case 170 -> Optional.of(MSCI_SGD_INDEX_FUTURES_PRICE);
            default -> Optional.empty();
        };
    }
}
