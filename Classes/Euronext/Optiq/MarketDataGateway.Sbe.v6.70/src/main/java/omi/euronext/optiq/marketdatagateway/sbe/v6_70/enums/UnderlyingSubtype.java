package omi.euronext.optiq.marketdatagateway.sbe.v6_70.enums;

import java.util.Optional;

/**
 * underlyingSubtype
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UnderlyingSubtype {

    /**
     * Basket
     */
    BASKET((short) 0, "Basket"),

    /**
     * Dividend
     */
    DIVIDEND((short) 1, "Dividend"),

    /**
     * ETF
     */
    ETF((short) 2, "ETF"),

    /**
     * Share
     */
    SHARE((short) 3, "Share"),

    /**
     * Dividend_Index
     */
    DIVIDEND_INDEX((short) 4, "Dividend_Index"),

    /**
     * Equity_Index
     */
    EQUITY_INDEX((short) 5, "Equity_Index"),

    /**
     * TRF_Index
     */
    TRF_INDEX((short) 6, "TRF_Index"),

    /**
     * Volatility_Index
     */
    VOLATILITY_INDEX((short) 7, "Volatility_Index"),

    /**
     * Future_On_Commodities
     */
    FUTURE_ON_COMMODITIES((short) 8, "Future_On_Commodities"),

    /**
     * FX_Cross_Rates
     */
    FX_CROSS_RATES((short) 9, "FX_Cross_Rates"),

    /**
     * FX_Emerging_Markets
     */
    FX_EMERGING_MARKETS((short) 10, "FX_Emerging_Markets"),

    /**
     * FX_Majors
     */
    FX_MAJORS((short) 11, "FX_Majors"),

    /**
     * Agricultural
     */
    AGRICULTURAL((short) 12, "Agricultural"),

    /**
     * Environmental
     */
    ENVIRONMENTAL((short) 13, "Environmental"),

    /**
     * Freight
     */
    FREIGHT((short) 14, "Freight"),

    /**
     * Fertilizer
     */
    FERTILIZER((short) 15, "Fertilizer"),

    /**
     * Industrial_products
     */
    INDUSTRIAL_PRODUCTS((short) 16, "Industrial_products"),

    /**
     * Inflation
     */
    INFLATION((short) 17, "Inflation"),

    /**
     * Multi_Commodity_Exotic
     */
    MULTI_COMMODITY_EXOTIC((short) 18, "Multi_Commodity_Exotic"),

    /**
     * Metals
     */
    METALS((short) 19, "Metals"),

    /**
     * Energy
     */
    ENERGY((short) 20, "Energy"),

    /**
     * Official_economic_statistics
     */
    OFFICIAL_ECONOMIC_STATISTICS((short) 21, "Official_economic_statistics"),

    /**
     * Other_C10
     */
    OTHER_C10((short) 22, "Other_C10"),

    /**
     * Other
     */
    OTHER((short) 23, "Other"),

    /**
     * Paper
     */
    PAPER((short) 24, "Paper"),

    /**
     * Polypropylene
     */
    POLYPROPYLENE((short) 25, "Polypropylene"),

    /**
     * Bonds_Basket
     */
    BONDS_BASKET((short) 26, "Bonds_Basket"),

    /**
     * underlyingSubtype
     */
    NO_VALUE((short) 255, "underlyingSubtype");

    private final short wire;

    private final String description;

    UnderlyingSubtype(short wire, String description) {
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
    public static Optional<UnderlyingSubtype> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(BASKET);
            case 1 -> Optional.of(DIVIDEND);
            case 2 -> Optional.of(ETF);
            case 3 -> Optional.of(SHARE);
            case 4 -> Optional.of(DIVIDEND_INDEX);
            case 5 -> Optional.of(EQUITY_INDEX);
            case 6 -> Optional.of(TRF_INDEX);
            case 7 -> Optional.of(VOLATILITY_INDEX);
            case 8 -> Optional.of(FUTURE_ON_COMMODITIES);
            case 9 -> Optional.of(FX_CROSS_RATES);
            case 10 -> Optional.of(FX_EMERGING_MARKETS);
            case 11 -> Optional.of(FX_MAJORS);
            case 12 -> Optional.of(AGRICULTURAL);
            case 13 -> Optional.of(ENVIRONMENTAL);
            case 14 -> Optional.of(FREIGHT);
            case 15 -> Optional.of(FERTILIZER);
            case 16 -> Optional.of(INDUSTRIAL_PRODUCTS);
            case 17 -> Optional.of(INFLATION);
            case 18 -> Optional.of(MULTI_COMMODITY_EXOTIC);
            case 19 -> Optional.of(METALS);
            case 20 -> Optional.of(ENERGY);
            case 21 -> Optional.of(OFFICIAL_ECONOMIC_STATISTICS);
            case 22 -> Optional.of(OTHER_C10);
            case 23 -> Optional.of(OTHER);
            case 24 -> Optional.of(PAPER);
            case 25 -> Optional.of(POLYPROPYLENE);
            case 26 -> Optional.of(BONDS_BASKET);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
