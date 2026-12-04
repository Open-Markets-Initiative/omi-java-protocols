package omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.enums;

import java.util.Optional;

/**
 * Market Code
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Market {

    /**
     * Cesc Index Futures Options
     */
    CESC_INDEX_FUTURES_OPTIONS((short) 1, "Cesc Index Futures Options"),

    /**
     * Stock Futures In Omd D Partition 1
     */
    STOCK_FUTURES_IN_OMD_D_PARTITION_1((short) 2, "Stock Futures In Omd D Partition 1"),

    /**
     * Three Year Exchange Fund Note Futures
     */
    THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES((short) 3, "Three Year Exchange Fund Note Futures"),

    /**
     * Mini Hang Seng Index Futures Options
     */
    MINI_HANG_SENG_INDEX_FUTURES_OPTIONS((short) 16, "Mini Hang Seng Index Futures Options"),

    /**
     * Weekly Stock Options In Omd D Partition 1
     */
    WEEKLY_STOCK_OPTIONS_IN_OMD_D_PARTITION_1((short) 18, "Weekly Stock Options In Omd D Partition 1"),

    /**
     * Stock Options In Omd D Partition 1
     */
    STOCK_OPTIONS_IN_OMD_D_PARTITION_1((short) 20, "Stock Options In Omd D Partition 1"),

    /**
     * Hibor
     */
    HIBOR((short) 24, "Hibor"),

    /**
     * Dividend Futures
     */
    DIVIDEND_FUTURES((short) 27, "Dividend Futures"),

    /**
     * Physically Settled Options On Futures Contracts On Hang Seng Index Futures
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_INDEX_FUTURES((short) 32, "Physically Settled Options On Futures Contracts On Hang Seng Index Futures"),

    /**
     * Hang Seng Index Futures Options
     */
    HANG_SENG_INDEX_FUTURES_OPTIONS((short) 34, "Hang Seng Index Futures Options"),

    /**
     * Flexible Hang Seng Index Options
     */
    FLEXIBLE_HANG_SENG_INDEX_OPTIONS((short) 35, "Flexible Hang Seng Index Options"),

    /**
     * Flexible Hang Seng China Enterprises Index Options
     */
    FLEXIBLE_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS((short) 37, "Flexible Hang Seng China Enterprises Index Options"),

    /**
     * Hang Seng China Enterprises Index Futures Options
     */
    HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES_OPTIONS((short) 38, "Hang Seng China Enterprises Index Futures Options"),

    /**
     * Weekly Hang Seng Index Options
     */
    WEEKLY_HANG_SENG_INDEX_OPTIONS((short) 39, "Weekly Hang Seng Index Options"),

    /**
     * Physically Settled Options On Futures Contracts On Hang Seng China Enterprises Index Futures
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_CHINA_ENTERPRISES_INDEX_FUTURES((short) 40, "Physically Settled Options On Futures Contracts On Hang Seng China Enterprises Index Futures"),

    /**
     * Hsi Volatility Index Futures
     */
    HSI_VOLATILITY_INDEX_FUTURES((short) 51, "Hsi Volatility Index Futures"),

    /**
     * Sector Index Futures
     */
    SECTOR_INDEX_FUTURES((short) 60, "Sector Index Futures"),

    /**
     * Renminbi Currency Futures Options
     */
    RENMINBI_CURRENCY_FUTURES_OPTIONS((short) 70, "Renminbi Currency Futures Options"),

    /**
     * Hang Seng Biotech Index Futures
     */
    HANG_SENG_BIOTECH_INDEX_FUTURES((short) 80, "Hang Seng Biotech Index Futures"),

    /**
     * Physically Settled Options On Futures Contracts On Hang Seng Tech Index Futures Options
     */
    PHYSICALLY_SETTLED_OPTIONS_ON_FUTURES_CONTRACTS_ON_HANG_SENG_TECH_INDEX_FUTURES_OPTIONS((short) 83, "Physically Settled Options On Futures Contracts On Hang Seng Tech Index Futures Options"),

    /**
     * Weekly Hang Seng Tech Index Options
     */
    WEEKLY_HANG_SENG_TECH_INDEX_OPTIONS((short) 84, "Weekly Hang Seng Tech Index Options"),

    /**
     * Hang Seng Tech Index Futures Options Hang Seng Index Hang Seng China Enterprises Index Gross Net Total Return Index Futures
     */
    HANG_SENG_TECH_INDEX_FUTURES_OPTIONS_HANG_SENG_INDEX_HANG_SENG_CHINA_ENTERPRISES_INDEX_GROSS_NET_TOTAL_RETURN_INDEX_FUTURES((short) 86, "Hang Seng Tech Index Futures Options Hang Seng Index Hang Seng China Enterprises Index Gross Net Total Return Index Futures"),

    /**
     * Weekly Hang Seng China Enterprises Index Options
     */
    WEEKLY_HANG_SENG_CHINA_ENTERPRISES_INDEX_OPTIONS((short) 87, "Weekly Hang Seng China Enterprises Index Options"),

    /**
     * Ibovespa Index Futures
     */
    IBOVESPA_INDEX_FUTURES((short) 93, "Ibovespa Index Futures"),

    /**
     * Sp Bse Sensex Index Futures
     */
    SP_BSE_SENSEX_INDEX_FUTURES((short) 96, "Sp Bse Sensex Index Futures"),

    /**
     * Ftsejse Top 40 Index Futures
     */
    FTSEJSE_TOP_40_INDEX_FUTURES((short) 99, "Ftsejse Top 40 Index Futures"),

    /**
     * Micex Index Futures
     */
    MICEX_INDEX_FUTURES((short) 102, "Micex Index Futures"),

    /**
     * Msci Ax J Futures Ntr
     */
    MSCI_AX_J_FUTURES_NTR((short) 108, "Msci Ax J Futures Ntr"),

    /**
     * Physically Settled Usd Silver Futures
     */
    PHYSICALLY_SETTLED_USD_SILVER_FUTURES((short) 111, "Physically Settled Usd Silver Futures"),

    /**
     * Physically Settled Cnh Silver Futures
     */
    PHYSICALLY_SETTLED_CNH_SILVER_FUTURES((short) 112, "Physically Settled Cnh Silver Futures"),

    /**
     * Physically Settled Cnh Gold Futures
     */
    PHYSICALLY_SETTLED_CNH_GOLD_FUTURES((short) 115, "Physically Settled Cnh Gold Futures"),

    /**
     * Physically Settled Usd Gold Futures
     */
    PHYSICALLY_SETTLED_USD_GOLD_FUTURES((short) 116, "Physically Settled Usd Gold Futures"),

    /**
     * 5 Year China Government Bond Futures
     */
    CHINA_5_YEAR_GOVERNMENT_BOND_FUTURES((short) 117, "5 Year China Government Bond Futures"),

    /**
     * Usd Base And Ferrous Futures
     */
    USD_BASE_AND_FERROUS_FUTURES((short) 118, "Usd Base And Ferrous Futures"),

    /**
     * Cnh London Metal Mini Futures
     */
    CNH_LONDON_METAL_MINI_FUTURES((short) 120, "Cnh London Metal Mini Futures"),

    /**
     * Cash Settled Rmb Currency Futures
     */
    CASH_SETTLED_RMB_CURRENCY_FUTURES((short) 122, "Cash Settled Rmb Currency Futures"),

    /**
     * Cash Settled Cnhusd Futures
     */
    CASH_SETTLED_CNHUSD_FUTURES((short) 125, "Cash Settled Cnhusd Futures"),

    /**
     * Stock Futures In Omd D Partition 3
     */
    STOCK_FUTURES_IN_OMD_D_PARTITION_3((short) 141, "Stock Futures In Omd D Partition 3"),

    /**
     * Stock Options In Omd D Partition 3
     */
    STOCK_OPTIONS_IN_OMD_D_PARTITION_3((short) 143, "Stock Options In Omd D Partition 3"),

    /**
     * Weekly Stock Options In Omd D Partition 3
     */
    WEEKLY_STOCK_OPTIONS_IN_OMD_D_PARTITION_3((short) 145, "Weekly Stock Options In Omd D Partition 3"),

    /**
     * Msci China A 50 Connect Index Futures
     */
    MSCI_CHINA_A50_CONNECT_INDEX_FUTURES((short) 153, "Msci China A 50 Connect Index Futures"),

    /**
     * Msci Jpy Index Futures Price Ntr
     */
    MSCI_JPY_INDEX_FUTURES_PRICE_NTR((short) 160, "Msci Jpy Index Futures Price Ntr"),

    /**
     * Msci Usd Index Futures Ntr
     */
    MSCI_USD_INDEX_FUTURES_NTR((short) 161, "Msci Usd Index Futures Ntr"),

    /**
     * Msci Usd Index Futures Options Price Market 163
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_163((short) 163, "Msci Usd Index Futures Options Price Market 163"),

    /**
     * Msci Usd Index Futures Options Price Market 164
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_164((short) 164, "Msci Usd Index Futures Options Price Market 164"),

    /**
     * Msci Usd Index Futures Options Price Market 166
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_166((short) 166, "Msci Usd Index Futures Options Price Market 166"),

    /**
     * Msci Usd Index Futures Options Price Market 168
     */
    MSCI_USD_INDEX_FUTURES_OPTIONS_PRICE_MARKET_168((short) 168, "Msci Usd Index Futures Options Price Market 168"),

    /**
     * Msci Sgd Index Futures Price
     */
    MSCI_SGD_INDEX_FUTURES_PRICE((short) 170, "Msci Sgd Index Futures Price");

    private final short wire;

    private final String description;

    Market(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<Market> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CESC_INDEX_FUTURES_OPTIONS);
            case 2 -> Optional.of(STOCK_FUTURES_IN_OMD_D_PARTITION_1);
            case 3 -> Optional.of(THREE_YEAR_EXCHANGE_FUND_NOTE_FUTURES);
            case 16 -> Optional.of(MINI_HANG_SENG_INDEX_FUTURES_OPTIONS);
            case 18 -> Optional.of(WEEKLY_STOCK_OPTIONS_IN_OMD_D_PARTITION_1);
            case 20 -> Optional.of(STOCK_OPTIONS_IN_OMD_D_PARTITION_1);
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
            case 93 -> Optional.of(IBOVESPA_INDEX_FUTURES);
            case 96 -> Optional.of(SP_BSE_SENSEX_INDEX_FUTURES);
            case 99 -> Optional.of(FTSEJSE_TOP_40_INDEX_FUTURES);
            case 102 -> Optional.of(MICEX_INDEX_FUTURES);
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
            case 141 -> Optional.of(STOCK_FUTURES_IN_OMD_D_PARTITION_3);
            case 143 -> Optional.of(STOCK_OPTIONS_IN_OMD_D_PARTITION_3);
            case 145 -> Optional.of(WEEKLY_STOCK_OPTIONS_IN_OMD_D_PARTITION_3);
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
