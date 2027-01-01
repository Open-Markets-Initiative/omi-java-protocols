package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_71.enums;

/**
 * underlyingSubtype
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UnderlyingSubtype {

    /**
     * Basket
     */
    BASKET((short) 0),

    /**
     * Dividend
     */
    DIVIDEND((short) 1),

    /**
     * ETF
     */
    ETF((short) 2),

    /**
     * Share
     */
    SHARE((short) 3),

    /**
     * Dividend_Index
     */
    DIVIDEND_INDEX((short) 4),

    /**
     * Equity_Index
     */
    EQUITY_INDEX((short) 5),

    /**
     * TRF_Index
     */
    TRF_INDEX((short) 6),

    /**
     * Volatility_Index
     */
    VOLATILITY_INDEX((short) 7),

    /**
     * Future_On_Commodities
     */
    FUTURE_ON_COMMODITIES((short) 8),

    /**
     * FX_Cross_Rates
     */
    FX_CROSS_RATES((short) 9),

    /**
     * FX_Emerging_Markets
     */
    FX_EMERGING_MARKETS((short) 10),

    /**
     * FX_Majors
     */
    FX_MAJORS((short) 11),

    /**
     * Agricultural
     */
    AGRICULTURAL((short) 12),

    /**
     * Environmental
     */
    ENVIRONMENTAL((short) 13),

    /**
     * Freight
     */
    FREIGHT((short) 14),

    /**
     * Fertilizer
     */
    FERTILIZER((short) 15),

    /**
     * Industrial_products
     */
    INDUSTRIAL_PRODUCTS((short) 16),

    /**
     * Inflation
     */
    INFLATION((short) 17),

    /**
     * Multi_Commodity_Exotic
     */
    MULTI_COMMODITY_EXOTIC((short) 18),

    /**
     * Metals
     */
    METALS((short) 19),

    /**
     * Energy
     */
    ENERGY((short) 20),

    /**
     * Official_economic_statistics
     */
    OFFICIAL_ECONOMIC_STATISTICS((short) 21),

    /**
     * Other_C10
     */
    OTHER_C10((short) 22),

    /**
     * Other
     */
    OTHER((short) 23),

    /**
     * Paper
     */
    PAPER((short) 24),

    /**
     * Polypropylene
     */
    POLYPROPYLENE((short) 25),

    /**
     * Bonds_Basket
     */
    BONDS_BASKET((short) 26),

    /**
     * underlyingSubtype
     */
    NO_VALUE((short) 255);

    private static final UnderlyingSubtype[] BY_WIRE = new UnderlyingSubtype[256];

    static {
        for (UnderlyingSubtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UnderlyingSubtype(short wire) {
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
    public static UnderlyingSubtype get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
