package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * "0":N/A, "1": stock overhead investment org. "2": derivative overhead investment org. "3": real-estate overhead investment org. "4": spot goods overhead investment org. "5": short-term financial overh.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InvestmentInstitutionTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0'),

    /**
     * Stock Overhead Investment Org
     */
    STOCK_OVERHEAD_INVESTMENT_ORG('1'),

    /**
     * Derivative Overhead Investment Org
     */
    DERIVATIVE_OVERHEAD_INVESTMENT_ORG('2'),

    /**
     * Real Estate Overhead Investment Org
     */
    REAL_ESTATE_OVERHEAD_INVESTMENT_ORG('3'),

    /**
     * Spot Goods Overhead Investment Org
     */
    SPOT_GOODS_OVERHEAD_INVESTMENT_ORG('4'),

    /**
     * Short Term Financial Overhead Investment Org
     */
    SHORT_TERM_FINANCIAL_OVERHEAD_INVESTMENT_ORG('5'),

    /**
     * Recycling Overhead Investment Org
     */
    RECYCLING_OVERHEAD_INVESTMENT_ORG('6'),

    /**
     * Special Assets Overhead Investment Org
     */
    SPECIAL_ASSETS_OVERHEAD_INVESTMENT_ORG('7'),

    /**
     * Bdc Investment Company
     */
    BDC_INVESTMENT_COMPANY('8'),

    /**
     * Bdc Beneficiary Certificate
     */
    BDC_BENEFICIARY_CERTIFICATE('9');

    private static final InvestmentInstitutionTypeCode[] BY_WIRE = new InvestmentInstitutionTypeCode[256];

    static {
        for (InvestmentInstitutionTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InvestmentInstitutionTypeCode(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static InvestmentInstitutionTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
