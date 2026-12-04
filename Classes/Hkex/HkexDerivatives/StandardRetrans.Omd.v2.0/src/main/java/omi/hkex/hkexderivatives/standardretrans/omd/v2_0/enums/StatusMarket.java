package omi.hkex.hkexderivatives.standardretrans.omd.v2_0.enums;

import java.util.Optional;

/**
 * Market Code
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum StatusMarket {

    /**
     * If Not Available
     */
    IF_NOT_AVAILABLE(0x0L, "If Not Available"),

    /**
     * CESC Index Futures / Options (Non-SOM)
     */
    CESC_INDEX_FUTURES_OPTIONS(0x1L, "CESC Index Futures / Options (Non-SOM)"),

    /**
     * Stock Futures (Non-SOM)
     */
    STOCK_FUTURES(0x2L, "Stock Futures (Non-SOM)"),

    /**
     * Three-Year Exchange Fund Note Futures (Non-SOM)
     */
    THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES(0x3L, "Three-Year Exchange Fund Note Futures (Non-SOM)"),

    /**
     * Mini Hang Seng Index Futures / Options (Non-SOM)
     */
    MINI_HANG_SENG_INDEX_FUTURES_OPTIONS(0x10L, "Mini Hang Seng Index Futures / Options (Non-SOM)"),

    /**
     * Stock Options (SOM)
     */
    STOCK_OPTIONS(0x14L, "Stock Options (SOM)"),

    /**
     * HIBOR (Non-SOM)
     */
    HIBOR(0x18L, "HIBOR (Non-SOM)"),

    /**
     * Dividend Futures (Non-SOM)
     */
    DIVIDEND_FUTURES(0x1BL, "Dividend Futures (Non-SOM)"),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES(0x20L, "Physically Settled Options on Futures Contracts on Hang Seng Index Futures (Non-SOM)"),

    /**
     * Hang Seng Index Futures / Options (Non-SOM)
     */
    HANG_SENG_INDEX_FUTURES_OPTIONS(0x22L, "Hang Seng Index Futures / Options (Non-SOM)"),

    /**
     * Flexible Hang Seng Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_INDEX_OPTIONS(0x23L, "Flexible Hang Seng Index Options (Non-SOM)"),

    /**
     * Flexible Hang Seng China Enterprises Index Options (Non-SOM)
     */
    FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(0x25L, "Flexible Hang Seng China Enterprises Index Options (Non-SOM)"),

    /**
     * Hang Seng China Enterprises Index Futures / Options (Non-SOM)
     */
    HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS(0x26L, "Hang Seng China Enterprises Index Futures / Options (Non-SOM)"),

    /**
     * Weekly Hang Seng Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_INDEX_OPTIONS(0x27L, "Weekly Hang Seng Index Options (Non-SOM)"),

    /**
     * Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES(0x28L, "Physically Settled Options on Futures Contracts on Hang Seng China Enterprises Index Futures (Non-SOM)"),

    /**
     * HSI Volatility Index Futures (Non-SOM)
     */
    HSI_VOLATILITY_INDEX_FUTURES(0x33L, "HSI Volatility Index Futures (Non-SOM)"),

    /**
     * Sector Index Futures (Non-SOM)
     */
    SECTOR_INDEX_FUTURES(0x3CL, "Sector Index Futures (Non-SOM)"),

    /**
     * Renminbi Currency Futures / Options (Non-SOM)
     */
    RENMINBI_CURRENCY_FUTURES_OPTIONS(0x46L, "Renminbi Currency Futures / Options (Non-SOM)"),

    /**
     * Hang Seng TECH Index Futures &amp; Options &amp; Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures (Non-SOM)
     */
    HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES(0x56L, "Hang Seng TECH Index Futures & Options & Hang Seng Index / Hang Seng China Enterprises Index (Gross / Net Total Return Index) Futures (Non-SOM)"),

    /**
     * Weekly Hang Seng China Enterprises Index Options (Non-SOM)
     */
    WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS(0x57L, "Weekly Hang Seng China Enterprises Index Options (Non-SOM)"),

    /**
     * IBOVESPA Index Futures (Non-SOM)
     */
    IBOVESPA_INDEX_FUTURES(0x5DL, "IBOVESPA Index Futures (Non-SOM)"),

    /**
     * S&amp;P BSE Sensex Index Futures (Non-SOM)
     */
    SP_BSE_SENSEX_INDEX_FUTURES(0x60L, "S&P BSE Sensex Index Futures (Non-SOM)"),

    /**
     * FTSE/JSE Top 40 Index Futures (Non-SOM)
     */
    FTSEJSE_TOP_40_INDEX_FUTURES(0x63L, "FTSE/JSE Top 40 Index Futures (Non-SOM)"),

    /**
     * MICEX Index Futures (Non-SOM)
     */
    MICEX_INDEX_FUTURES(0x66L, "MICEX Index Futures (Non-SOM)"),

    /**
     * MSCI AxJ Futures (NTR) (Non-SOM)
     */
    MSCI_AX_J_FUTURES_NTR(0x6CL, "MSCI AxJ Futures (NTR) (Non-SOM)"),

    /**
     * Physically settled USD Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_SILVER_FUTURES(0x6FL, "Physically settled USD Silver Futures (Non-SOM)"),

    /**
     * Physically settled CNH Silver Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_SILVER_FUTURES(0x70L, "Physically settled CNH Silver Futures (Non-SOM)"),

    /**
     * Physically Settled CNH Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_CNH_GOLD_FUTURES(0x73L, "Physically Settled CNH Gold Futures (Non-SOM)"),

    /**
     * Physically Settled USD Gold Futures (Non-SOM)
     */
    PHYSICALLY_SETTLED_USD_GOLD_FUTURES(0x74L, "Physically Settled USD Gold Futures (Non-SOM)"),

    /**
     * MOF T-Bond Futures (Non-SOM)
     */
    MOF_T_BOND_FUTURES(0x75L, "MOF T-Bond Futures (Non-SOM)"),

    /**
     * USD Base and Ferrous Futures (Non-SOM)
     */
    USD_BASE_AND_FERROUS_FUTURES(0x76L, "USD Base and Ferrous Futures (Non-SOM)"),

    /**
     * CNH London Metal Mini Futures (Non-SOM)
     */
    CNH_LONDON_METAL_MINI_FUTURES(0x78L, "CNH London Metal Mini Futures (Non-SOM)"),

    /**
     * Cash-Settled RMB Currency Futures (Non-SOM)
     */
    CASH_SETTLED_RMB_CURRENCY_FUTURES(0x7AL, "Cash-Settled RMB Currency Futures (Non-SOM)"),

    /**
     * Cash-Settled CNHUSD Futures (Non-SOM)
     */
    CASH_SETTLED_CNHUSD_FUTURES(0x7DL, "Cash-Settled CNHUSD Futures (Non-SOM)"),

    /**
     * MSCI China A 50 Connect Index Futures (Non-SOM)
     */
    MSCI_CHINA_A50_CONNECT_INDEX_FUTURES(0x99L, "MSCI China A 50 Connect Index Futures (Non-SOM)"),

    /**
     * MSCI JPY Index Futures (Price &amp; NTR) (Non-SOM)
     */
    MSCI_JPY_INDEX_FUTURES_PRICE_NTR(0xA0L, "MSCI JPY Index Futures (Price & NTR) (Non-SOM)"),

    /**
     * MSCI USD Index Futures (NTR) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_NTR(0xA1L, "MSCI USD Index Futures (NTR) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163(0xA3L, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164(0xA4L, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166(0xA6L, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI USD Index Futures &amp; Options (Price) (Non-SOM)
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168(0xA8L, "MSCI USD Index Futures & Options (Price) (Non-SOM)"),

    /**
     * MSCI SGD Index Futures (Price) (Non-SOM)
     */
    MSCI_SGD_INDEX_FUTURES_PRICE(0xAAL, "MSCI SGD Index Futures (Price) (Non-SOM)");

    private final long wire;

    private final String description;

    StatusMarket(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<StatusMarket> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(IF_NOT_AVAILABLE);
        }
        if (wire == 1L) {
            return Optional.of(CESC_INDEX_FUTURES_OPTIONS);
        }
        if (wire == 2L) {
            return Optional.of(STOCK_FUTURES);
        }
        if (wire == 3L) {
            return Optional.of(THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES);
        }
        if (wire == 16L) {
            return Optional.of(MINI_HANG_SENG_INDEX_FUTURES_OPTIONS);
        }
        if (wire == 20L) {
            return Optional.of(STOCK_OPTIONS);
        }
        if (wire == 24L) {
            return Optional.of(HIBOR);
        }
        if (wire == 27L) {
            return Optional.of(DIVIDEND_FUTURES);
        }
        if (wire == 32L) {
            return Optional.of(PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES);
        }
        if (wire == 34L) {
            return Optional.of(HANG_SENG_INDEX_FUTURES_OPTIONS);
        }
        if (wire == 35L) {
            return Optional.of(FLEXIBLE_HANG_SENG_INDEX_OPTIONS);
        }
        if (wire == 37L) {
            return Optional.of(FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS);
        }
        if (wire == 38L) {
            return Optional.of(HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS);
        }
        if (wire == 39L) {
            return Optional.of(WEEKLY_HANG_SENG_INDEX_OPTIONS);
        }
        if (wire == 40L) {
            return Optional.of(PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES);
        }
        if (wire == 51L) {
            return Optional.of(HSI_VOLATILITY_INDEX_FUTURES);
        }
        if (wire == 60L) {
            return Optional.of(SECTOR_INDEX_FUTURES);
        }
        if (wire == 70L) {
            return Optional.of(RENMINBI_CURRENCY_FUTURES_OPTIONS);
        }
        if (wire == 86L) {
            return Optional.of(HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES);
        }
        if (wire == 87L) {
            return Optional.of(WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS);
        }
        if (wire == 93L) {
            return Optional.of(IBOVESPA_INDEX_FUTURES);
        }
        if (wire == 96L) {
            return Optional.of(SP_BSE_SENSEX_INDEX_FUTURES);
        }
        if (wire == 99L) {
            return Optional.of(FTSEJSE_TOP_40_INDEX_FUTURES);
        }
        if (wire == 102L) {
            return Optional.of(MICEX_INDEX_FUTURES);
        }
        if (wire == 108L) {
            return Optional.of(MSCI_AX_J_FUTURES_NTR);
        }
        if (wire == 111L) {
            return Optional.of(PHYSICALLY_SETTLED_USD_SILVER_FUTURES);
        }
        if (wire == 112L) {
            return Optional.of(PHYSICALLY_SETTLED_CNH_SILVER_FUTURES);
        }
        if (wire == 115L) {
            return Optional.of(PHYSICALLY_SETTLED_CNH_GOLD_FUTURES);
        }
        if (wire == 116L) {
            return Optional.of(PHYSICALLY_SETTLED_USD_GOLD_FUTURES);
        }
        if (wire == 117L) {
            return Optional.of(MOF_T_BOND_FUTURES);
        }
        if (wire == 118L) {
            return Optional.of(USD_BASE_AND_FERROUS_FUTURES);
        }
        if (wire == 120L) {
            return Optional.of(CNH_LONDON_METAL_MINI_FUTURES);
        }
        if (wire == 122L) {
            return Optional.of(CASH_SETTLED_RMB_CURRENCY_FUTURES);
        }
        if (wire == 125L) {
            return Optional.of(CASH_SETTLED_CNHUSD_FUTURES);
        }
        if (wire == 153L) {
            return Optional.of(MSCI_CHINA_A50_CONNECT_INDEX_FUTURES);
        }
        if (wire == 160L) {
            return Optional.of(MSCI_JPY_INDEX_FUTURES_PRICE_NTR);
        }
        if (wire == 161L) {
            return Optional.of(MSCI_USD_INDEX_FUTURES_NTR);
        }
        if (wire == 163L) {
            return Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163);
        }
        if (wire == 164L) {
            return Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164);
        }
        if (wire == 166L) {
            return Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166);
        }
        if (wire == 168L) {
            return Optional.of(MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168);
        }
        if (wire == 170L) {
            return Optional.of(MSCI_SGD_INDEX_FUTURES_PRICE);
        }
        return Optional.empty();
    }
}
