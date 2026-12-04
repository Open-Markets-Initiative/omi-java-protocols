package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_69.enums;

/**
 * exchangeCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExchangeCode {

    /**
     * Amsterdam_Equity_Derivatives
     */
    AMSTERDAM_EQUITY_DERIVATIVES('A'),

    /**
     * Brussels_Equity_Derivatives
     */
    BRUSSELS_EQUITY_DERIVATIVES('B'),

    /**
     * Paris_Equity_Underlyings
     */
    PARIS_EQUITY_UNDERLYINGS('C'),

    /**
     * Brussels_Cash_Underlyings
     */
    BRUSSELS_CASH_UNDERLYINGS('D'),

    /**
     * Brussels_Index_Derivatives
     */
    BRUSSELS_INDEX_DERIVATIVES('F'),

    /**
     * Amsterdam_Cash_Underlyings
     */
    AMSTERDAM_CASH_UNDERLYINGS('G'),

    /**
     * Lisbon_Cash_Underlyings
     */
    LISBON_CASH_UNDERLYINGS('H'),

    /**
     * Paris_Index_Derivatives
     */
    PARIS_INDEX_DERIVATIVES('J'),

    /**
     * Amsterdam_Index_Derivatives
     */
    AMSTERDAM_INDEX_DERIVATIVES('K'),

    /**
     * Lisbon_Index_Derivatives
     */
    LISBON_INDEX_DERIVATIVES('M'),

    /**
     * Paris_Equity_Derivatives
     */
    PARIS_EQUITY_DERIVATIVES('P'),

    /**
     * Amsterdam_Commodities_Derivatives
     */
    AMSTERDAM_COMMODITIES_DERIVATIVES('R'),

    /**
     * Lisbon_Equity_Derivatives
     */
    LISBON_EQUITY_DERIVATIVES('S'),

    /**
     * Paris_Commodities_Derivatives
     */
    PARIS_COMMODITIES_DERIVATIVES('Y'),

    /**
     * Amsterdam_Currency_Derivatives
     */
    AMSTERDAM_CURRENCY_DERIVATIVES('Z'),

    /**
     * Oslo_Index_Derivatives
     */
    OSLO_INDEX_DERIVATIVES('N'),

    /**
     * Oslo_Equity_Derivatives
     */
    OSLO_EQUITY_DERIVATIVES('O'),

    /**
     * Oslo_Cash_Underlying
     */
    OSLO_CASH_UNDERLYING('L'),

    /**
     * Milan_Cash_Underlying
     */
    MILAN_CASH_UNDERLYING('U'),

    /**
     * Milan_Index_Derivatives
     */
    MILAN_INDEX_DERIVATIVES('I'),

    /**
     * Milan_Equity_Derivatives
     */
    MILAN_EQUITY_DERIVATIVES('E'),

    /**
     * Milan_Interest_Rate_Derivatives
     */
    MILAN_INTEREST_RATE_DERIVATIVES('T'),

    /**
     * Euronext_Amsterdam___Other_Commodities
     */
    EURONEXT_AMSTERDAM_OTHER_COMMODITIES('V'),

    /**
     * Athens_Equity_Derivatives
     */
    ATHENS_EQUITY_DERIVATIVES('X'),

    /**
     * Athens_Index_Derivatives
     */
    ATHENS_INDEX_DERIVATIVES('Q'),

    /**
     * Athens_Cash_Underlying
     */
    ATHENS_CASH_UNDERLYING('W');

    private static final ExchangeCode[] BY_WIRE = new ExchangeCode[256];

    static {
        for (ExchangeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExchangeCode(char wire) {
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
    public static ExchangeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
