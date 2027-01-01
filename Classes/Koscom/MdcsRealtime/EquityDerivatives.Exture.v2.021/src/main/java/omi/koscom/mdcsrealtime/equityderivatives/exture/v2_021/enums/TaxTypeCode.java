package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Dividend Income Tax, Securities Transaction Tax, etc.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TaxTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Non Taxation
     */
    NON_TAXATION('1', "Non Taxation"),

    /**
     * Dividend Income Tax Holding Period Tax
     */
    DIVIDEND_INCOME_TAX_HOLDING_PERIOD_TAX('2', "Dividend Income Tax Holding Period Tax"),

    /**
     * Securities Transaction Tax Corporate Type Etf
     */
    SECURITIES_TRANSACTION_TAX_CORPORATE_TYPE_ETF('3', "Securities Transaction Tax Corporate Type Etf"),

    /**
     * Dividend Income Tax Foreign Stock Investment Etf
     */
    DIVIDEND_INCOME_TAX_FOREIGN_STOCK_INVESTMENT_ETF('4', "Dividend Income Tax Foreign Stock Investment Etf"),

    /**
     * Dividend Income Tax Separate Taxation Real Estate Etf
     */
    DIVIDEND_INCOME_TAX_SEPARATE_TAXATION_REAL_ESTATE_ETF('5', "Dividend Income Tax Separate Taxation Real Estate Etf"),

    /**
     * Securities Transaction Tax Bdc Investment Company
     */
    SECURITIES_TRANSACTION_TAX_BDC_INVESTMENT_COMPANY('6', "Securities Transaction Tax Bdc Investment Company"),

    /**
     * Dividend Income Tax Bdc Beneficiary Certificate
     */
    DIVIDEND_INCOME_TAX_BDC_BENEFICIARY_CERTIFICATE('7', "Dividend Income Tax Bdc Beneficiary Certificate"),

    /**
     * Non Taxation Separate Taxation On Real Estate Etf
     */
    NON_TAXATION_SEPARATE_TAXATION_ON_REAL_ESTATE_ETF('8', "Non Taxation Separate Taxation On Real Estate Etf");

    private final char wire;

    private final String description;

    TaxTypeCode(char wire, String description) {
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
    public static Optional<TaxTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(NON_TAXATION);
            case '2' -> Optional.of(DIVIDEND_INCOME_TAX_HOLDING_PERIOD_TAX);
            case '3' -> Optional.of(SECURITIES_TRANSACTION_TAX_CORPORATE_TYPE_ETF);
            case '4' -> Optional.of(DIVIDEND_INCOME_TAX_FOREIGN_STOCK_INVESTMENT_ETF);
            case '5' -> Optional.of(DIVIDEND_INCOME_TAX_SEPARATE_TAXATION_REAL_ESTATE_ETF);
            case '6' -> Optional.of(SECURITIES_TRANSACTION_TAX_BDC_INVESTMENT_COMPANY);
            case '7' -> Optional.of(DIVIDEND_INCOME_TAX_BDC_BENEFICIARY_CERTIFICATE);
            case '8' -> Optional.of(NON_TAXATION_SEPARATE_TAXATION_ON_REAL_ESTATE_ETF);
            default -> Optional.empty();
        };
    }
}
