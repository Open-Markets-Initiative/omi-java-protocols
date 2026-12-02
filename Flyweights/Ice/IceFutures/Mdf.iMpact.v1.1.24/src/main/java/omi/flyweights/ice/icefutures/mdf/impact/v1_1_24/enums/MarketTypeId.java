package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums;

/**
 * See Appendix C for the list of market types and IDs.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketTypeId {

    /**
     * Financial Gas
     */
    FINANCIAL_GAS((short) 0),

    /**
     * Financial Power
     */
    FINANCIAL_POWER((short) 1),

    /**
     * Oil
     */
    OIL((short) 2),

    /**
     * Ipe Natural Gas Futures
     */
    IPE_NATURAL_GAS_FUTURES((short) 3),

    /**
     * Ipe Gas Oil Futures
     */
    IPE_GAS_OIL_FUTURES((short) 4),

    /**
     * Ipe Brent Futures
     */
    IPE_BRENT_FUTURES((short) 5),

    /**
     * Ipe Uk Electricity Futures Peak
     */
    IPE_UK_ELECTRICITY_FUTURES_PEAK((short) 7),

    /**
     * Ipe Uk Electricity Futures Base
     */
    IPE_UK_ELECTRICITY_FUTURES_BASE((short) 8),

    /**
     * Ice Wti Crude Futures
     */
    ICE_WTI_CRUDE_FUTURES((short) 9),

    /**
     * G C Newcastle Coal Futures
     */
    GC_NEWCASTLE_COAL_FUTURES((short) 10),

    /**
     * Ice Brent Wti Futures Spread
     */
    ICE_BRENT_WTI_FUTURES_SPREAD((short) 11),

    /**
     * Ipeecx European Emissions
     */
    IPEECX_EUROPEAN_EMISSIONS((short) 12),

    /**
     * Ice Heating Oil Futures
     */
    ICE_HEATING_OIL_FUTURES((short) 13),

    /**
     * Ice Heating Oil Wti Futures Crack
     */
    ICE_HEATING_OIL_WTI_FUTURES_CRACK((short) 14),

    /**
     * Ice Nyh Rbob Gasoline Futures
     */
    ICE_NYH_RBOB_GASOLINE_FUTURES((short) 15),

    /**
     * Ice Nyh Rbob Gasoline Wti Futures Crack
     */
    ICE_NYH_RBOB_GASOLINE_WTI_FUTURES_CRACK((short) 16),

    /**
     * Ice Rotterdam Coal Futures
     */
    ICE_ROTTERDAM_COAL_FUTURES((short) 17),

    /**
     * Ice Richards Bay Coal Futures
     */
    ICE_RICHARDS_BAY_COAL_FUTURES((short) 18),

    /**
     * Ice Rotterdam Richards Bay Coal Futures Spread
     */
    ICE_ROTTERDAM_RICHARDS_BAY_COAL_FUTURES_SPREAD((short) 19),

    /**
     * Cocoa
     */
    COCOA((short) 20),

    /**
     * Coffee C
     */
    COFFEE_C((short) 21),

    /**
     * Cotton No 2
     */
    COTTON_NO_2((short) 22),

    /**
     * Fcoj A
     */
    FCOJ_A((short) 23),

    /**
     * Sugar No 11
     */
    SUGAR_NO_11((short) 24),

    /**
     * Heat Rate Spread
     */
    HEAT_RATE_SPREAD((short) 25),

    /**
     * Us Dollar Index
     */
    US_DOLLAR_INDEX((short) 26),

    /**
     * Canadian Oilseeds
     */
    CANADIAN_OILSEEDS((short) 36),

    /**
     * Ecx Cer Futures
     */
    ECX_CER_FUTURES((short) 38),

    /**
     * Foreign Exchange
     */
    FOREIGN_EXCHANGE((short) 39),

    /**
     * Financial Index Data
     */
    FINANCIAL_INDEX_DATA((short) 40),

    /**
     * Sugar No 16
     */
    SUGAR_NO_16((short) 41),

    /**
     * Ecx Euacer Futures Spread
     */
    ECX_EUACER_FUTURES_SPREAD((short) 42),

    /**
     * Henry Hub
     */
    HENRY_HUB((short) 44),

    /**
     * Dutch Ttf Gas Futures
     */
    DUTCH_TTF_GAS_FUTURES((short) 48),

    /**
     * German Natural Gas Futures
     */
    GERMAN_NATURAL_GAS_FUTURES((short) 50),

    /**
     * European Gas Spreads
     */
    EUROPEAN_GAS_SPREADS((short) 51),

    /**
     * Canadian Financial Gas
     */
    CANADIAN_FINANCIAL_GAS((short) 53),

    /**
     * Ngx Canadian Physical Crude
     */
    NGX_CANADIAN_PHYSICAL_CRUDE((short) 54),

    /**
     * Us Coal Futures
     */
    US_COAL_FUTURES((short) 55),

    /**
     * Fob Indo Subbit Coal Futures
     */
    FOB_INDO_SUBBIT_COAL_FUTURES((short) 57),

    /**
     * Heating Oil Brent Futures Crack
     */
    HEATING_OIL_BRENT_FUTURES_CRACK((short) 58),

    /**
     * Nyh Rbob Gasoline Brent Futures Crack
     */
    NYH_RBOB_GASOLINE_BRENT_FUTURES_CRACK((short) 59),

    /**
     * Wet Freight
     */
    WET_FREIGHT((short) 60),

    /**
     * Dry Freight
     */
    DRY_FREIGHT((short) 61),

    /**
     * Ferrous Metals
     */
    FERROUS_METALS((short) 62),

    /**
     * Platts Variable Oil
     */
    PLATTS_VARIABLE_OIL((short) 63),

    /**
     * Nyh Rbob Gasoline Heating Oil Spread
     */
    NYH_RBOB_GASOLINE_HEATING_OIL_SPREAD((short) 66),

    /**
     * Physical Environmental
     */
    PHYSICAL_ENVIRONMENTAL((short) 69),

    /**
     * Heating Oil Ls Gasoil Futures Spread
     */
    HEATING_OIL_LS_GASOIL_FUTURES_SPREAD((short) 70),

    /**
     * Ls Gasoil Brent Futures Crack
     */
    LS_GASOIL_BRENT_FUTURES_CRACK((short) 71),

    /**
     * Nyh Rbob Gasoline Ls Gasoil Futures Spread
     */
    NYH_RBOB_GASOLINE_LS_GASOIL_FUTURES_SPREAD((short) 72),

    /**
     * Ecx Euaa Futures
     */
    ECX_EUAA_FUTURES((short) 84),

    /**
     * Ecx Cereuaa Futures Spread
     */
    ECX_CEREUAA_FUTURES_SPREAD((short) 85),

    /**
     * Ecx Euaaeua Futures Spread
     */
    ECX_EUAAEUA_FUTURES_SPREAD((short) 86),

    /**
     * Soybean
     */
    SOYBEAN((short) 89),

    /**
     * Ecx Eua Eib Auction
     */
    ECX_EUA_EIB_AUCTION((short) 92),

    /**
     * Financial Lng
     */
    FINANCIAL_LNG((short) 93),

    /**
     * Eua Uk Auction
     */
    EUA_UK_AUCTION((short) 95),

    /**
     * Euaa Uk Auction
     */
    EUAA_UK_AUCTION((short) 96),

    /**
     * Cfr South China Coal Futures
     */
    CFR_SOUTH_CHINA_COAL_FUTURES((short) 97),

    /**
     * Belgian Power Futures
     */
    BELGIAN_POWER_FUTURES((short) 98),

    /**
     * Dutch Power Futures
     */
    DUTCH_POWER_FUTURES((short) 99),

    /**
     * G C Newcastle Fob Indo Subbit Coal Futures Spread
     */
    GC_NEWCASTLE_FOB_INDO_SUBBIT_COAL_FUTURES_SPREAD((short) 100),

    /**
     * Richards Bayg C Newcastle Coal Futures Spread
     */
    RICHARDS_BAYG_C_NEWCASTLE_COAL_FUTURES_SPREAD((short) 101),

    /**
     * Fcoj A Mini
     */
    FCOJ_A_MINI((short) 102),

    /**
     * Cif Us
     */
    CIF_US((short) 104),

    /**
     * D 6 Rin
     */
    D6_RIN((short) 108),

    /**
     * European Power Spreads
     */
    EUROPEAN_POWER_SPREADS((short) 111),

    /**
     * Taqa
     */
    TAQA((short) 112),

    /**
     * Belgian Ztp Gas Spot
     */
    BELGIAN_ZTP_GAS_SPOT((short) 113),

    /**
     * Dutch Ttf Gas Spot
     */
    DUTCH_TTF_GAS_SPOT((short) 114),

    /**
     * Dutch Ttf Gas Storage
     */
    DUTCH_TTF_GAS_STORAGE((short) 115),

    /**
     * European Gas Spot Spreads
     */
    EUROPEAN_GAS_SPOT_SPREADS((short) 116),

    /**
     * Belgian Ztp Gas Futures
     */
    BELGIAN_ZTP_GAS_FUTURES((short) 117),

    /**
     * Uk Ocm Gas Spot
     */
    UK_OCM_GAS_SPOT((short) 118),

    /**
     * Belgian Gas Spreads
     */
    BELGIAN_GAS_SPREADS((short) 119),

    /**
     * Financial Olefins
     */
    FINANCIAL_OLEFINS((short) 124),

    /**
     * Financial Monomers
     */
    FINANCIAL_MONOMERS((short) 125),

    /**
     * Platts Variable Oil Urals
     */
    PLATTS_VARIABLE_OIL_URALS((short) 126),

    /**
     * Endex Spot Market Indices
     */
    ENDEX_SPOT_MARKET_INDICES((short) 127),

    /**
     * Interest Rate Futures
     */
    INTEREST_RATE_FUTURES((short) 131),

    /**
     * Singapore Energy
     */
    SINGAPORE_ENERGY((short) 133),

    /**
     * Singapore Financials
     */
    SINGAPORE_FINANCIALS((short) 134),

    /**
     * Singapore Metals
     */
    SINGAPORE_METALS((short) 135),

    /**
     * Italian Natural Gas Futures
     */
    ITALIAN_NATURAL_GAS_FUTURES((short) 136),

    /**
     * Italian Power Futures
     */
    ITALIAN_POWER_FUTURES((short) 137),

    /**
     * Credit Swap Data
     */
    CREDIT_SWAP_DATA((short) 139),

    /**
     * Gold Fixing
     */
    GOLD_FIXING((short) 140),

    /**
     * North Sea Partials
     */
    NORTH_SEA_PARTIALS((short) 141),

    /**
     * Eu Financial Power Spreads
     */
    EU_FINANCIAL_POWER_SPREADS((short) 142),

    /**
     * Eu Financial Power Futures
     */
    EU_FINANCIAL_POWER_FUTURES((short) 143),

    /**
     * Oil Cad
     */
    OIL_CAD((short) 144),

    /**
     * Silver Fixing
     */
    SILVER_FIXING((short) 147),

    /**
     * Uk Spark Spread
     */
    UK_SPARK_SPREAD((short) 149),

    /**
     * Uk Ocm Physical Gas Spot
     */
    UK_OCM_PHYSICAL_GAS_SPOT((short) 150),

    /**
     * Japan Domestic Waterborne
     */
    JAPAN_DOMESTIC_WATERBORNE((short) 152),

    /**
     * Daily Metals
     */
    DAILY_METALS((short) 154),

    /**
     * Brix Energia Fin
     */
    BRIX_ENERGIA_FIN((short) 155),

    /**
     * Japan Domestic Rack
     */
    JAPAN_DOMESTIC_RACK((short) 156),

    /**
     * Financial Us Lng
     */
    FINANCIAL_US_LNG((short) 157),

    /**
     * Ice Rotterdam Newcastle Coal Futures Spread
     */
    ICE_ROTTERDAM_NEWCASTLE_COAL_FUTURES_SPREAD((short) 160),

    /**
     * Oil Americas
     */
    OIL_AMERICAS((short) 165),

    /**
     * Platts Petrochemical
     */
    PLATTS_PETROCHEMICAL((short) 167),

    /**
     * Permian Wti Futures
     */
    PERMIAN_WTI_FUTURES((short) 168),

    /**
     * Endex Equity Indices
     */
    ENDEX_EQUITY_INDICES((short) 170),

    /**
     * Endex Single Stock Options
     */
    ENDEX_SINGLE_STOCK_OPTIONS((short) 171),

    /**
     * Ifus Ice Indices
     */
    IFUS_ICE_INDICES((short) 172),

    /**
     * Platts Asia Bunker
     */
    PLATTS_ASIA_BUNKER((short) 173),

    /**
     * Sofr Futures
     */
    SOFR_FUTURES((short) 177),

    /**
     * Digital Asset Futures
     */
    DIGITAL_ASSET_FUTURES((short) 178),

    /**
     * Permian Brent Futures Spread
     */
    PERMIAN_BRENT_FUTURES_SPREAD((short) 179),

    /**
     * Permian Wti Futures Spread
     */
    PERMIAN_WTI_FUTURES_SPREAD((short) 180),

    /**
     * Liffe Sti Rs
     */
    LIFFE_STI_RS((short) 200),

    /**
     * Liffe Bonds
     */
    LIFFE_BONDS((short) 202),

    /**
     * Liffe Swapnotes
     */
    LIFFE_SWAPNOTES((short) 203),

    /**
     * Liffe Commodities
     */
    LIFFE_COMMODITIES((short) 205),

    /**
     * Metals
     */
    METALS((short) 206),

    /**
     * Ifus Equity Indices
     */
    IFUS_EQUITY_INDICES((short) 207),

    /**
     * Gcf Repo
     */
    GCF_REPO((short) 208),

    /**
     * Liffe Three Month Euro And Eonia
     */
    LIFFE_THREE_MONTH_EURO_AND_EONIA((short) 209),

    /**
     * Eurodollar
     */
    EURODOLLAR((short) 210),

    /**
     * Liffe Equity Derivatives Non Us Based
     */
    LIFFE_EQUITY_DERIVATIVES_NON_US_BASED((short) 211),

    /**
     * Liffe Equity Derivatives Us Based
     */
    LIFFE_EQUITY_DERIVATIVES_US_BASED((short) 212),

    /**
     * Liffe Index Options
     */
    LIFFE_INDEX_OPTIONS((short) 213),

    /**
     * Liffe Index Futures Us Restricted
     */
    LIFFE_INDEX_FUTURES_US_RESTRICTED((short) 214),

    /**
     * Liffe Index Futures Non Us Restricted
     */
    LIFFE_INDEX_FUTURES_NON_US_RESTRICTED((short) 215),

    /**
     * Physical Gas
     */
    PHYSICAL_GAS((short) 305),

    /**
     * Power
     */
    POWER((short) 306),

    /**
     * Ngx Physical Gas
     */
    NGX_PHYSICAL_GAS((short) 314),

    /**
     * Ngx Financial Power
     */
    NGX_FINANCIAL_POWER((short) 315),

    /**
     * Ngx Financial Gas
     */
    NGX_FINANCIAL_GAS((short) 316),

    /**
     * Financial Ngl
     */
    FINANCIAL_NGL((short) 317),

    /**
     * Olefins Polymers
     */
    OLEFINS_POLYMERS((short) 318),

    /**
     * Physical Ngl
     */
    PHYSICAL_NGL((short) 319),

    /**
     * Physical Oil
     */
    PHYSICAL_OIL((short) 320),

    /**
     * Test Ipe
     */
    TEST_IPE((short) 600),

    /**
     * Test Nybot
     */
    TEST_NYBOT((short) 601),

    /**
     * Test Ndex
     */
    TEST_NDEX((short) 602),

    /**
     * Test Liffeuk 1
     */
    TEST_LIFFEUK_1((short) 603),

    /**
     * Test Liffeuk 2
     */
    TEST_LIFFEUK_2((short) 604);

    private static final MarketTypeId[] VALUES = values();

    private final short wire;

    MarketTypeId(short wire) {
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
    public static MarketTypeId get(short wire) {
        for (MarketTypeId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
