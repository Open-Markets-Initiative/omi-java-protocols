package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Dividend Income Tax, Securities Transaction Tax, etc.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TaxTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0'),

    /**
     * Non Taxation
     */
    NON_TAXATION('1'),

    /**
     * Dividend Income Tax Holding Period Tax
     */
    DIVIDEND_INCOME_TAX_HOLDING_PERIOD_TAX('2'),

    /**
     * Securities Transaction Tax Corporate Type Etf
     */
    SECURITIES_TRANSACTION_TAX_CORPORATE_TYPE_ETF('3'),

    /**
     * Dividend Income Tax Foreign Stock Investment Etf
     */
    DIVIDEND_INCOME_TAX_FOREIGN_STOCK_INVESTMENT_ETF('4'),

    /**
     * Dividend Income Tax Separate Taxation Real Estate Etf
     */
    DIVIDEND_INCOME_TAX_SEPARATE_TAXATION_REAL_ESTATE_ETF('5'),

    /**
     * Securities Transaction Tax Bdc Investment Company
     */
    SECURITIES_TRANSACTION_TAX_BDC_INVESTMENT_COMPANY('6'),

    /**
     * Dividend Income Tax Bdc Beneficiary Certificate
     */
    DIVIDEND_INCOME_TAX_BDC_BENEFICIARY_CERTIFICATE('7'),

    /**
     * Non Taxation Separate Taxation On Real Estate Etf
     */
    NON_TAXATION_SEPARATE_TAXATION_ON_REAL_ESTATE_ETF('8');

    private static final TaxTypeCode[] BY_WIRE = new TaxTypeCode[256];

    static {
        for (TaxTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TaxTypeCode(char wire) {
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
    public static TaxTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
