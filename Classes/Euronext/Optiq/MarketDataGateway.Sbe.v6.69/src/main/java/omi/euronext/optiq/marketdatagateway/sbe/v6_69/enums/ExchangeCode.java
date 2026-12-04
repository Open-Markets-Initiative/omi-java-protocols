package omi.euronext.optiq.marketdatagateway.sbe.v6_69.enums;

import java.util.Optional;

/**
 * exchangeCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeCode {

    /**
     * Amsterdam_Equity_Derivatives
     */
    AMSTERDAM_EQUITY_DERIVATIVES('A', "Amsterdam_Equity_Derivatives"),

    /**
     * Brussels_Equity_Derivatives
     */
    BRUSSELS_EQUITY_DERIVATIVES('B', "Brussels_Equity_Derivatives"),

    /**
     * Paris_Equity_Underlyings
     */
    PARIS_EQUITY_UNDERLYINGS('C', "Paris_Equity_Underlyings"),

    /**
     * Brussels_Cash_Underlyings
     */
    BRUSSELS_CASH_UNDERLYINGS('D', "Brussels_Cash_Underlyings"),

    /**
     * Brussels_Index_Derivatives
     */
    BRUSSELS_INDEX_DERIVATIVES('F', "Brussels_Index_Derivatives"),

    /**
     * Amsterdam_Cash_Underlyings
     */
    AMSTERDAM_CASH_UNDERLYINGS('G', "Amsterdam_Cash_Underlyings"),

    /**
     * Lisbon_Cash_Underlyings
     */
    LISBON_CASH_UNDERLYINGS('H', "Lisbon_Cash_Underlyings"),

    /**
     * Paris_Index_Derivatives
     */
    PARIS_INDEX_DERIVATIVES('J', "Paris_Index_Derivatives"),

    /**
     * Amsterdam_Index_Derivatives
     */
    AMSTERDAM_INDEX_DERIVATIVES('K', "Amsterdam_Index_Derivatives"),

    /**
     * Lisbon_Index_Derivatives
     */
    LISBON_INDEX_DERIVATIVES('M', "Lisbon_Index_Derivatives"),

    /**
     * Paris_Equity_Derivatives
     */
    PARIS_EQUITY_DERIVATIVES('P', "Paris_Equity_Derivatives"),

    /**
     * Amsterdam_Commodities_Derivatives
     */
    AMSTERDAM_COMMODITIES_DERIVATIVES('R', "Amsterdam_Commodities_Derivatives"),

    /**
     * Lisbon_Equity_Derivatives
     */
    LISBON_EQUITY_DERIVATIVES('S', "Lisbon_Equity_Derivatives"),

    /**
     * Paris_Commodities_Derivatives
     */
    PARIS_COMMODITIES_DERIVATIVES('Y', "Paris_Commodities_Derivatives"),

    /**
     * Amsterdam_Currency_Derivatives
     */
    AMSTERDAM_CURRENCY_DERIVATIVES('Z', "Amsterdam_Currency_Derivatives"),

    /**
     * Oslo_Index_Derivatives
     */
    OSLO_INDEX_DERIVATIVES('N', "Oslo_Index_Derivatives"),

    /**
     * Oslo_Equity_Derivatives
     */
    OSLO_EQUITY_DERIVATIVES('O', "Oslo_Equity_Derivatives"),

    /**
     * Oslo_Cash_Underlying
     */
    OSLO_CASH_UNDERLYING('L', "Oslo_Cash_Underlying"),

    /**
     * Milan_Cash_Underlying
     */
    MILAN_CASH_UNDERLYING('U', "Milan_Cash_Underlying"),

    /**
     * Milan_Index_Derivatives
     */
    MILAN_INDEX_DERIVATIVES('I', "Milan_Index_Derivatives"),

    /**
     * Milan_Equity_Derivatives
     */
    MILAN_EQUITY_DERIVATIVES('E', "Milan_Equity_Derivatives"),

    /**
     * Milan_Interest_Rate_Derivatives
     */
    MILAN_INTEREST_RATE_DERIVATIVES('T', "Milan_Interest_Rate_Derivatives"),

    /**
     * Euronext_Amsterdam___Other_Commodities
     */
    EURONEXT_AMSTERDAM_OTHER_COMMODITIES('V', "Euronext_Amsterdam___Other_Commodities"),

    /**
     * Athens_Equity_Derivatives
     */
    ATHENS_EQUITY_DERIVATIVES('X', "Athens_Equity_Derivatives"),

    /**
     * Athens_Index_Derivatives
     */
    ATHENS_INDEX_DERIVATIVES('Q', "Athens_Index_Derivatives"),

    /**
     * Athens_Cash_Underlying
     */
    ATHENS_CASH_UNDERLYING('W', "Athens_Cash_Underlying");

    private final char wire;

    private final String description;

    ExchangeCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<ExchangeCode> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(AMSTERDAM_EQUITY_DERIVATIVES);
            case 'B' -> Optional.of(BRUSSELS_EQUITY_DERIVATIVES);
            case 'C' -> Optional.of(PARIS_EQUITY_UNDERLYINGS);
            case 'D' -> Optional.of(BRUSSELS_CASH_UNDERLYINGS);
            case 'F' -> Optional.of(BRUSSELS_INDEX_DERIVATIVES);
            case 'G' -> Optional.of(AMSTERDAM_CASH_UNDERLYINGS);
            case 'H' -> Optional.of(LISBON_CASH_UNDERLYINGS);
            case 'J' -> Optional.of(PARIS_INDEX_DERIVATIVES);
            case 'K' -> Optional.of(AMSTERDAM_INDEX_DERIVATIVES);
            case 'M' -> Optional.of(LISBON_INDEX_DERIVATIVES);
            case 'P' -> Optional.of(PARIS_EQUITY_DERIVATIVES);
            case 'R' -> Optional.of(AMSTERDAM_COMMODITIES_DERIVATIVES);
            case 'S' -> Optional.of(LISBON_EQUITY_DERIVATIVES);
            case 'Y' -> Optional.of(PARIS_COMMODITIES_DERIVATIVES);
            case 'Z' -> Optional.of(AMSTERDAM_CURRENCY_DERIVATIVES);
            case 'N' -> Optional.of(OSLO_INDEX_DERIVATIVES);
            case 'O' -> Optional.of(OSLO_EQUITY_DERIVATIVES);
            case 'L' -> Optional.of(OSLO_CASH_UNDERLYING);
            case 'U' -> Optional.of(MILAN_CASH_UNDERLYING);
            case 'I' -> Optional.of(MILAN_INDEX_DERIVATIVES);
            case 'E' -> Optional.of(MILAN_EQUITY_DERIVATIVES);
            case 'T' -> Optional.of(MILAN_INTEREST_RATE_DERIVATIVES);
            case 'V' -> Optional.of(EURONEXT_AMSTERDAM_OTHER_COMMODITIES);
            case 'X' -> Optional.of(ATHENS_EQUITY_DERIVATIVES);
            case 'Q' -> Optional.of(ATHENS_INDEX_DERIVATIVES);
            case 'W' -> Optional.of(ATHENS_CASH_UNDERLYING);
            default -> Optional.empty();
        };
    }
}
