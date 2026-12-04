package omi.euronext.optiq.streamproregulatory.sbe.v6_67.enums;

import java.util.Optional;

/**
 * subsegment
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Subsegment {

    /**
     * Funds
     */
    FUNDS((short) 1, "Funds"),

    /**
     * FixedIncome
     */
    FIXED_INCOME((short) 2, "FixedIncome"),

    /**
     * BourseDeLuxembourg
     */
    BOURSE_DE_LUXEMBOURG((short) 3, "BourseDeLuxembourg"),

    /**
     * WarrantsandCertificates
     */
    WARRANTSAND_CERTIFICATES((short) 4, "WarrantsandCertificates"),

    /**
     * EquitiesFrance
     */
    EQUITIES_FRANCE((short) 5, "EquitiesFrance"),

    /**
     * EquitiesNetherlands
     */
    EQUITIES_NETHERLANDS((short) 6, "EquitiesNetherlands"),

    /**
     * EquitiesBelgium
     */
    EQUITIES_BELGIUM((short) 7, "EquitiesBelgium"),

    /**
     * EquitiesPortugal
     */
    EQUITIES_PORTUGAL((short) 8, "EquitiesPortugal"),

    /**
     * EquitiesDublin
     */
    EQUITIES_DUBLIN((short) 9, "EquitiesDublin"),

    /**
     * EquitiesNorway
     */
    EQUITIES_NORWAY((short) 10, "EquitiesNorway"),

    /**
     * BestofBook
     */
    BESTOF_BOOK((short) 11, "BestofBook"),

    /**
     * FixedIncomeNordicABM
     */
    FIXED_INCOME_NORDIC_ABM((short) 12, "FixedIncomeNordicABM"),

    /**
     * EuronextIndices
     */
    EURONEXT_INDICES((short) 13, "EuronextIndices"),

    /**
     * EuronextiNAVs
     */
    EURONEXTI_NA_VS((short) 14, "EuronextiNAVs"),

    /**
     * EuronextDublinIndices
     */
    EURONEXT_DUBLIN_INDICES((short) 15, "EuronextDublinIndices"),

    /**
     * CommodityDerivatives
     */
    COMMODITY_DERIVATIVES((short) 16, "CommodityDerivatives"),

    /**
     * CurrencyDerivatives
     */
    CURRENCY_DERIVATIVES((short) 17, "CurrencyDerivatives"),

    /**
     * EquitiesItaly
     */
    EQUITIES_ITALY((short) 18, "EquitiesItaly"),

    /**
     * EquitiesTAH
     */
    EQUITIES_TAH((short) 19, "EquitiesTAH"),

    /**
     * EquityDerivativesFrance
     */
    EQUITY_DERIVATIVES_FRANCE((short) 20, "EquityDerivativesFrance"),

    /**
     * EquityDerivativesNetherlands
     */
    EQUITY_DERIVATIVES_NETHERLANDS((short) 21, "EquityDerivativesNetherlands"),

    /**
     * EquityDerivativesOther
     */
    EQUITY_DERIVATIVES_OTHER((short) 22, "EquityDerivativesOther"),

    /**
     * IndexOptionsFrance
     */
    INDEX_OPTIONS_FRANCE((short) 23, "IndexOptionsFrance"),

    /**
     * IndexOptionsNetherlands
     */
    INDEX_OPTIONS_NETHERLANDS((short) 24, "IndexOptionsNetherlands"),

    /**
     * IndexDerivativesOther
     */
    INDEX_DERIVATIVES_OTHER((short) 25, "IndexDerivativesOther"),

    /**
     * IndexFuturesFrance
     */
    INDEX_FUTURES_FRANCE((short) 26, "IndexFuturesFrance"),

    /**
     * IndexFuturesNetherlands
     */
    INDEX_FUTURES_NETHERLANDS((short) 27, "IndexFuturesNetherlands"),

    /**
     * IndexFuturesItaly
     */
    INDEX_FUTURES_ITALY((short) 28, "IndexFuturesItaly"),

    /**
     * APASIQuotes
     */
    APASI_QUOTES((short) 29, "APASIQuotes"),

    /**
     * APATradePublication
     */
    APA_TRADE_PUBLICATION((short) 30, "APATradePublication"),

    /**
     * BestOfBookFunds
     */
    BEST_OF_BOOK_FUNDS((short) 31, "BestOfBookFunds"),

    /**
     * ETFAccess
     */
    ETF_ACCESS((short) 32, "ETFAccess"),

    /**
     * Block
     */
    BLOCK((short) 33, "Block"),

    /**
     * Forex
     */
    FOREX((short) 34, "Forex"),

    /**
     * IrishBondsandFunds
     */
    IRISH_BONDSAND_FUNDS((short) 35, "IrishBondsandFunds"),

    /**
     * EquityDerivativesItaly
     */
    EQUITY_DERIVATIVES_ITALY((short) 36, "EquityDerivativesItaly"),

    /**
     * IndexOptionsItaly
     */
    INDEX_OPTIONS_ITALY((short) 37, "IndexOptionsItaly"),

    /**
     * CommodityEnergies
     */
    COMMODITY_ENERGIES((short) 38, "CommodityEnergies"),

    /**
     * FundsETFItaly
     */
    FUNDS_ETF_ITALY((short) 39, "FundsETFItaly"),

    /**
     * FixedIncomeItaly
     */
    FIXED_INCOME_ITALY((short) 40, "FixedIncomeItaly"),

    /**
     * WarrantsItaly
     */
    WARRANTS_ITALY((short) 41, "WarrantsItaly"),

    /**
     * FixedIncomeETLX
     */
    FIXED_INCOME_ETLX((short) 42, "FixedIncomeETLX"),

    /**
     * WarrantsETLX
     */
    WARRANTS_ETLX((short) 43, "WarrantsETLX"),

    /**
     * EquitiesETLX
     */
    EQUITIES_ETLX((short) 44, "EquitiesETLX"),

    /**
     * EquitiesGEM
     */
    EQUITIES_GEM((short) 45, "EquitiesGEM"),

    /**
     * EquitiesIPOFrance
     */
    EQUITIES_IPO_FRANCE((short) 46, "EquitiesIPOFrance"),

    /**
     * EquitiesSSE
     */
    EQUITIES_SSE((short) 150, "EquitiesSSE"),

    /**
     * subsegment
     */
    NO_VALUE((short) 255, "subsegment");

    private final short wire;

    private final String description;

    Subsegment(short wire, String description) {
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
    public static Optional<Subsegment> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(FUNDS);
            case 2 -> Optional.of(FIXED_INCOME);
            case 3 -> Optional.of(BOURSE_DE_LUXEMBOURG);
            case 4 -> Optional.of(WARRANTSAND_CERTIFICATES);
            case 5 -> Optional.of(EQUITIES_FRANCE);
            case 6 -> Optional.of(EQUITIES_NETHERLANDS);
            case 7 -> Optional.of(EQUITIES_BELGIUM);
            case 8 -> Optional.of(EQUITIES_PORTUGAL);
            case 9 -> Optional.of(EQUITIES_DUBLIN);
            case 10 -> Optional.of(EQUITIES_NORWAY);
            case 11 -> Optional.of(BESTOF_BOOK);
            case 12 -> Optional.of(FIXED_INCOME_NORDIC_ABM);
            case 13 -> Optional.of(EURONEXT_INDICES);
            case 14 -> Optional.of(EURONEXTI_NA_VS);
            case 15 -> Optional.of(EURONEXT_DUBLIN_INDICES);
            case 16 -> Optional.of(COMMODITY_DERIVATIVES);
            case 17 -> Optional.of(CURRENCY_DERIVATIVES);
            case 18 -> Optional.of(EQUITIES_ITALY);
            case 19 -> Optional.of(EQUITIES_TAH);
            case 20 -> Optional.of(EQUITY_DERIVATIVES_FRANCE);
            case 21 -> Optional.of(EQUITY_DERIVATIVES_NETHERLANDS);
            case 22 -> Optional.of(EQUITY_DERIVATIVES_OTHER);
            case 23 -> Optional.of(INDEX_OPTIONS_FRANCE);
            case 24 -> Optional.of(INDEX_OPTIONS_NETHERLANDS);
            case 25 -> Optional.of(INDEX_DERIVATIVES_OTHER);
            case 26 -> Optional.of(INDEX_FUTURES_FRANCE);
            case 27 -> Optional.of(INDEX_FUTURES_NETHERLANDS);
            case 28 -> Optional.of(INDEX_FUTURES_ITALY);
            case 29 -> Optional.of(APASI_QUOTES);
            case 30 -> Optional.of(APA_TRADE_PUBLICATION);
            case 31 -> Optional.of(BEST_OF_BOOK_FUNDS);
            case 32 -> Optional.of(ETF_ACCESS);
            case 33 -> Optional.of(BLOCK);
            case 34 -> Optional.of(FOREX);
            case 35 -> Optional.of(IRISH_BONDSAND_FUNDS);
            case 36 -> Optional.of(EQUITY_DERIVATIVES_ITALY);
            case 37 -> Optional.of(INDEX_OPTIONS_ITALY);
            case 38 -> Optional.of(COMMODITY_ENERGIES);
            case 39 -> Optional.of(FUNDS_ETF_ITALY);
            case 40 -> Optional.of(FIXED_INCOME_ITALY);
            case 41 -> Optional.of(WARRANTS_ITALY);
            case 42 -> Optional.of(FIXED_INCOME_ETLX);
            case 43 -> Optional.of(WARRANTS_ETLX);
            case 44 -> Optional.of(EQUITIES_ETLX);
            case 45 -> Optional.of(EQUITIES_GEM);
            case 46 -> Optional.of(EQUITIES_IPO_FRANCE);
            case 150 -> Optional.of(EQUITIES_SSE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
