package omi.hkex.hkexderivatives.combinedretrans.omd.v2_3.enums;

import java.util.Optional;

/**
 * Market Code
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum Market {

    /**
     * CESC Index Futures / Options
     */
    CESC_INDEX_FUTURES_OPTIONS(1, "CESC Index Futures / Options"),

    /**
     * Stock Futures
     */
    STOCK_FUTURES_MARKET_2(2, "Stock Futures"),

    /**
     * Mini Hang Seng Index Futures / Options
     */
    MINI_HANG_SENG_INDEX_FUTURES_OPTIONS(16, "Mini Hang Seng Index Futures / Options"),

    /**
     * Weekly Stock Options
     */
    WEEKLY_STOCK_OPTIONS_MARKET_18(18, "Weekly Stock Options"),

    /**
     * Stock Options
     */
    STOCK_OPTIONS_MARKET_20(20, "Stock Options"),

    /**
     * HIBOR
     */
    HIBOR(24, "HIBOR"),

    /**
     * Dividend Futures
     */
    DIVIDEND_FUTURES(27, "Dividend Futures"),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng Index Futures
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES(32, "Physically Settled Options on Futures Contracts on Hang Seng Index Futures"),

    /**
     * Hang Seng Index Futures / Options
     */
    HANG_SENG_INDEX_FUTURES_OPTIONS(34, "Hang Seng Index Futures / Options"),

    /**
     * Flexible Hang Seng Index Options
     */
    FLEXIBLE_HANG_SENG_INDEX_OPTIONS(35, "Flexible Hang Seng Index Options"),

    /**
     * Flexible Hang Seng China Enterprises Index Options
     */
    FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(37, "Flexible Hang Seng China Enterprises Index Options"),

    /**
     * Hang Seng China Enterprises Index Futures / Options
     */
    HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS(38, "Hang Seng China Enterprises Index Futures / Options"),

    /**
     * Weekly Hang Seng Index Options
     */
    WEEKLY_HANG_SENG_INDEX_OPTIONS(39, "Weekly Hang Seng Index Options"),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES(40, "Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures"),

    /**
     * HSI Volatility Index Futures
     */
    HSI_VOLATILITY_INDEX_FUTURES(51, "HSI Volatility Index Futures"),

    /**
     * Sector Index Futures
     */
    SECTOR_INDEX_FUTURES(60, "Sector Index Futures"),

    /**
     * Renminbi Currency Futures / Options
     */
    RENMINBI_CURRENCY_FUTURES_OPTIONS(70, "Renminbi Currency Futures / Options"),

    /**
     * Hang Seng Biotech Index Futures
     */
    HANG_SENG_BIOTECH_INDEX_FUTURES(80, "Hang Seng Biotech Index Futures"),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng TECH Index Futures Options
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_TECH_INDEX_FUTURES_OPTIONS(83, "Physically Settled Options on Futures Contracts on Hang Seng TECH Index Futures Options"),

    /**
     * Weekly Hang Seng TECH Index Options
     */
    WEEKLY_HANG_SENG_TECH_INDEX_OPTIONS(84, "Weekly Hang Seng TECH Index Options"),

    /**
     * Hang Seng TECH Index Futures &amp; Options &amp; Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures
     */
    HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES(86, "Hang Seng TECH Index Futures & Options & Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures"),

    /**
     * Weekly Hang Seng China Enterprises Index Options
     */
    WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(87, "Weekly Hang Seng China Enterprises Index Options"),

    /**
     * MSCI AxJ Futures (NTR)
     */
    MSCI_AX_J_FUTURES_NTR(108, "MSCI AxJ Futures (NTR)"),

    /**
     * Physically settled USD Silver Futures
     */
    PHYSICALLY_SETTLED_USD_SILVER_FUTURES(111, "Physically settled USD Silver Futures"),

    /**
     * Physically settled CNH Silver Futures
     */
    PHYSICALLY_SETTLED_CNH_SILVER_FUTURES(112, "Physically settled CNH Silver Futures"),

    /**
     * Physically Settled CNH Gold Futures
     */
    PHYSICALLY_SETTLED_CNH_GOLD_FUTURES(115, "Physically Settled CNH Gold Futures"),

    /**
     * Physically Settled USD Gold Futures
     */
    PHYSICALLY_SETTLED_USD_GOLD_FUTURES(116, "Physically Settled USD Gold Futures"),

    /**
     * 5-Year China Government Bond Futures
     */
    CHINA_5_YEAR_GOVERNMENT_BOND_FUTURES(117, "5-Year China Government Bond Futures"),

    /**
     * USD Base and Ferrous Futures
     */
    USD_BASE_AND_FERROUS_FUTURES(118, "USD Base and Ferrous Futures"),

    /**
     * CNH London Metal Mini Futures
     */
    CNH_LONDON_METAL_MINI_FUTURES(120, "CNH London Metal Mini Futures"),

    /**
     * Cash-Settled RMB Currency Futures
     */
    CASH_SETTLED_RMB_CURRENCY_FUTURES(122, "Cash-Settled RMB Currency Futures"),

    /**
     * Cash-Settled CNHUSD Futures
     */
    CASH_SETTLED_CNHUSD_FUTURES(125, "Cash-Settled CNHUSD Futures"),

    /**
     * Stock Futures
     */
    STOCK_FUTURES_MARKET_141(141, "Stock Futures"),

    /**
     * Stock Options
     */
    STOCK_OPTIONS_MARKET_143(143, "Stock Options"),

    /**
     * Weekly Stock Options
     */
    WEEKLY_STOCK_OPTIONS_MARKET_145(145, "Weekly Stock Options"),

    /**
     * MSCI China A 50 Connect Index Futures
     */
    MSCI_CHINA_A50_CONNECT_INDEX_FUTURES(153, "MSCI China A 50 Connect Index Futures"),

    /**
     * MSCI USD Index Futures (NTR)
     */
    MSCI_USD_INDEX_FUTURES_NTR(161, "MSCI USD Index Futures (NTR)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163(163, "MSCI USD Index Futures & Options (Price)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164(164, "MSCI USD Index Futures & Options (Price)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166(166, "MSCI USD Index Futures & Options (Price)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168(168, "MSCI USD Index Futures & Options (Price)"),

    /**
     * MSCI SGD Index Futures (Price)
     */
    MSCI_SGD_INDEX_FUTURES_PRICE(170, "MSCI SGD Index Futures (Price)");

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
            case 2 -> Optional.of(STOCK_FUTURES_MARKET_2);
            case 16 -> Optional.of(MINI_HANG_SENG_INDEX_FUTURES_OPTIONS);
            case 18 -> Optional.of(WEEKLY_STOCK_OPTIONS_MARKET_18);
            case 20 -> Optional.of(STOCK_OPTIONS_MARKET_20);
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
            case 80 -> Optional.of(HANG_SENG_BIOTECH_INDEX_FUTURES);
            case 83 -> Optional.of(PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_TECH_INDEX_FUTURES_OPTIONS);
            case 84 -> Optional.of(WEEKLY_HANG_SENG_TECH_INDEX_OPTIONS);
            case 86 -> Optional.of(HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES);
            case 87 -> Optional.of(WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS);
            case 108 -> Optional.of(MSCI_AX_J_FUTURES_NTR);
            case 111 -> Optional.of(PHYSICALLY_SETTLED_USD_SILVER_FUTURES);
            case 112 -> Optional.of(PHYSICALLY_SETTLED_CNH_SILVER_FUTURES);
            case 115 -> Optional.of(PHYSICALLY_SETTLED_CNH_GOLD_FUTURES);
            case 116 -> Optional.of(PHYSICALLY_SETTLED_USD_GOLD_FUTURES);
            case 117 -> Optional.of(CHINA_5_YEAR_GOVERNMENT_BOND_FUTURES);
            case 118 -> Optional.of(USD_BASE_AND_FERROUS_FUTURES);
            case 120 -> Optional.of(CNH_LONDON_METAL_MINI_FUTURES);
            case 122 -> Optional.of(CASH_SETTLED_RMB_CURRENCY_FUTURES);
            case 125 -> Optional.of(CASH_SETTLED_CNHUSD_FUTURES);
            case 141 -> Optional.of(STOCK_FUTURES_MARKET_141);
            case 143 -> Optional.of(STOCK_OPTIONS_MARKET_143);
            case 145 -> Optional.of(WEEKLY_STOCK_OPTIONS_MARKET_145);
            case 153 -> Optional.of(MSCI_CHINA_A50_CONNECT_INDEX_FUTURES);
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
