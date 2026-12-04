package omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.enums;

/**
 * subsegment
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Subsegment {

    /**
     * Funds
     */
    FUNDS((short) 1),

    /**
     * FixedIncome
     */
    FIXED_INCOME((short) 2),

    /**
     * BourseDeLuxembourg
     */
    BOURSE_DE_LUXEMBOURG((short) 3),

    /**
     * WarrantsandCertificates
     */
    WARRANTSAND_CERTIFICATES((short) 4),

    /**
     * EquitiesFrance
     */
    EQUITIES_FRANCE((short) 5),

    /**
     * EquitiesNetherlands
     */
    EQUITIES_NETHERLANDS((short) 6),

    /**
     * EquitiesBelgium
     */
    EQUITIES_BELGIUM((short) 7),

    /**
     * EquitiesPortugal
     */
    EQUITIES_PORTUGAL((short) 8),

    /**
     * EquitiesDublin
     */
    EQUITIES_DUBLIN((short) 9),

    /**
     * EquitiesNorway
     */
    EQUITIES_NORWAY((short) 10),

    /**
     * BestofBook
     */
    BESTOF_BOOK((short) 11),

    /**
     * FixedIncomeNordicABM
     */
    FIXED_INCOME_NORDIC_ABM((short) 12),

    /**
     * EuronextIndices
     */
    EURONEXT_INDICES((short) 13),

    /**
     * EuronextiNAVs
     */
    EURONEXTI_NA_VS((short) 14),

    /**
     * EuronextDublinIndices
     */
    EURONEXT_DUBLIN_INDICES((short) 15),

    /**
     * CommodityDerivatives
     */
    COMMODITY_DERIVATIVES((short) 16),

    /**
     * CurrencyDerivatives
     */
    CURRENCY_DERIVATIVES((short) 17),

    /**
     * EquitiesItaly
     */
    EQUITIES_ITALY((short) 18),

    /**
     * EquitiesTAH
     */
    EQUITIES_TAH((short) 19),

    /**
     * EquityDerivativesFrance
     */
    EQUITY_DERIVATIVES_FRANCE((short) 20),

    /**
     * EquityDerivativesNetherlands
     */
    EQUITY_DERIVATIVES_NETHERLANDS((short) 21),

    /**
     * EquityDerivativesOther
     */
    EQUITY_DERIVATIVES_OTHER((short) 22),

    /**
     * IndexOptionsFrance
     */
    INDEX_OPTIONS_FRANCE((short) 23),

    /**
     * IndexOptionsNetherlands
     */
    INDEX_OPTIONS_NETHERLANDS((short) 24),

    /**
     * IndexDerivativesOther
     */
    INDEX_DERIVATIVES_OTHER((short) 25),

    /**
     * IndexFuturesFrance
     */
    INDEX_FUTURES_FRANCE((short) 26),

    /**
     * IndexFuturesNetherlands
     */
    INDEX_FUTURES_NETHERLANDS((short) 27),

    /**
     * IndexFuturesItaly
     */
    INDEX_FUTURES_ITALY((short) 28),

    /**
     * APASIQuotes
     */
    APASI_QUOTES((short) 29),

    /**
     * APATradePublication
     */
    APA_TRADE_PUBLICATION((short) 30),

    /**
     * BestOfBookFunds
     */
    BEST_OF_BOOK_FUNDS((short) 31),

    /**
     * ETFAccess
     */
    ETF_ACCESS((short) 32),

    /**
     * Block
     */
    BLOCK((short) 33),

    /**
     * Forex
     */
    FOREX((short) 34),

    /**
     * IrishBondsandFunds
     */
    IRISH_BONDSAND_FUNDS((short) 35),

    /**
     * EquityDerivativesItaly
     */
    EQUITY_DERIVATIVES_ITALY((short) 36),

    /**
     * IndexOptionsItaly
     */
    INDEX_OPTIONS_ITALY((short) 37),

    /**
     * CommodityEnergies
     */
    COMMODITY_ENERGIES((short) 38),

    /**
     * FundsETFItaly
     */
    FUNDS_ETF_ITALY((short) 39),

    /**
     * FixedIncomeItaly
     */
    FIXED_INCOME_ITALY((short) 40),

    /**
     * WarrantsItaly
     */
    WARRANTS_ITALY((short) 41),

    /**
     * FixedIncomeETLX
     */
    FIXED_INCOME_ETLX((short) 42),

    /**
     * WarrantsETLX
     */
    WARRANTS_ETLX((short) 43),

    /**
     * EquitiesETLX
     */
    EQUITIES_ETLX((short) 44),

    /**
     * EquitiesGEM
     */
    EQUITIES_GEM((short) 45),

    /**
     * EquitiesIPOFrance
     */
    EQUITIES_IPO_FRANCE((short) 46),

    /**
     * EquitiesSSE
     */
    EQUITIES_SSE((short) 150),

    /**
     * subsegment
     */
    NO_VALUE((short) 255);

    private static final Subsegment[] BY_WIRE = new Subsegment[256];

    static {
        for (Subsegment value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Subsegment(short wire) {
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
    public static Subsegment get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
