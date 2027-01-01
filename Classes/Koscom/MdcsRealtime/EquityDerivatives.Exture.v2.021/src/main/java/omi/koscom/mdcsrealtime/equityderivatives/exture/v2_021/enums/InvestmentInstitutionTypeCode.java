package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * "0":N/A, "1": stock overhead investment org. "2": derivative overhead investment org. "3": real-estate overhead investment org. "4": spot goods overhead investment org. "5": short-term financial overh.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InvestmentInstitutionTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Stock Overhead Investment Org
     */
    STOCK_OVERHEAD_INVESTMENT_ORG('1', "Stock Overhead Investment Org"),

    /**
     * Derivative Overhead Investment Org
     */
    DERIVATIVE_OVERHEAD_INVESTMENT_ORG('2', "Derivative Overhead Investment Org"),

    /**
     * Real Estate Overhead Investment Org
     */
    REAL_ESTATE_OVERHEAD_INVESTMENT_ORG('3', "Real Estate Overhead Investment Org"),

    /**
     * Spot Goods Overhead Investment Org
     */
    SPOT_GOODS_OVERHEAD_INVESTMENT_ORG('4', "Spot Goods Overhead Investment Org"),

    /**
     * Short Term Financial Overhead Investment Org
     */
    SHORT_TERM_FINANCIAL_OVERHEAD_INVESTMENT_ORG('5', "Short Term Financial Overhead Investment Org"),

    /**
     * Recycling Overhead Investment Org
     */
    RECYCLING_OVERHEAD_INVESTMENT_ORG('6', "Recycling Overhead Investment Org"),

    /**
     * Special Assets Overhead Investment Org
     */
    SPECIAL_ASSETS_OVERHEAD_INVESTMENT_ORG('7', "Special Assets Overhead Investment Org"),

    /**
     * Bdc Investment Company
     */
    BDC_INVESTMENT_COMPANY('8', "Bdc Investment Company"),

    /**
     * Bdc Beneficiary Certificate
     */
    BDC_BENEFICIARY_CERTIFICATE('9', "Bdc Beneficiary Certificate");

    private final char wire;

    private final String description;

    InvestmentInstitutionTypeCode(char wire, String description) {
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
    public static Optional<InvestmentInstitutionTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(STOCK_OVERHEAD_INVESTMENT_ORG);
            case '2' -> Optional.of(DERIVATIVE_OVERHEAD_INVESTMENT_ORG);
            case '3' -> Optional.of(REAL_ESTATE_OVERHEAD_INVESTMENT_ORG);
            case '4' -> Optional.of(SPOT_GOODS_OVERHEAD_INVESTMENT_ORG);
            case '5' -> Optional.of(SHORT_TERM_FINANCIAL_OVERHEAD_INVESTMENT_ORG);
            case '6' -> Optional.of(RECYCLING_OVERHEAD_INVESTMENT_ORG);
            case '7' -> Optional.of(SPECIAL_ASSETS_OVERHEAD_INVESTMENT_ORG);
            case '8' -> Optional.of(BDC_INVESTMENT_COMPANY);
            case '9' -> Optional.of(BDC_BENEFICIARY_CERTIFICATE);
            default -> Optional.empty();
        };
    }
}
