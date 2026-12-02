package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_44.enums;

/**
 * Product type of the security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProductType {

    /**
     * Equity Ordinary Shares
     */
    EQUITY_ORDINARY_SHARES((short) 1),

    /**
     * Equity Preference Shares
     */
    EQUITY_PREFERENCE_SHARES((short) 2),

    /**
     * Equity Rights
     */
    EQUITY_RIGHTS((short) 6),

    /**
     * Equity Depository Receipt Hdr Ordinary Shares
     */
    EQUITY_DEPOSITORY_RECEIPT_HDR_ORDINARY_SHARES((short) 7),

    /**
     * Equity Depository Receipt Hdr Preference Shares
     */
    EQUITY_DEPOSITORY_RECEIPT_HDR_PREFERENCE_SHARES((short) 12),

    /**
     * Equity Spac Shares
     */
    EQUITY_SPAC_SHARES((short) 24),

    /**
     * Warrant Derivative Warrant Dw
     */
    WARRANT_DERIVATIVE_WARRANT_DW((short) 3),

    /**
     * Warrant Callable Bull Bear Contract Cbbc
     */
    WARRANT_CALLABLE_BULL_BEAR_CONTRACT_CBBC((short) 11),

    /**
     * Warrant Equity Warrant
     */
    WARRANT_EQUITY_WARRANT((short) 13),

    /**
     * Warrant Equity Linked Instrument Eli
     */
    WARRANT_EQUITY_LINKED_INSTRUMENT_ELI((short) 14),

    /**
     * Warrant Inline Warrant
     */
    WARRANT_INLINE_WARRANT((short) 15),

    /**
     * Warrant Spac Warrants
     */
    WARRANT_SPAC_WARRANTS((short) 21),

    /**
     * Bond Debt Security
     */
    BOND_DEBT_SECURITY((short) 4),

    /**
     * Trust Real Estate Investment Trust Reit
     */
    TRUST_REAL_ESTATE_INVESTMENT_TRUST_REIT((short) 8),

    /**
     * Trust Other Unit Trusts
     */
    TRUST_OTHER_UNIT_TRUSTS((short) 9),

    /**
     * Trust Leveraged And Inverse Product Lip
     */
    TRUST_LEVERAGED_AND_INVERSE_PRODUCT_LIP((short) 10),

    /**
     * Trust Equity Etf
     */
    TRUST_EQUITY_ETF((short) 16),

    /**
     * Trust Fixed Income And Money Market Etf
     */
    TRUST_FIXED_INCOME_AND_MONEY_MARKET_ETF((short) 17),

    /**
     * Trust Commodities Etf
     */
    TRUST_COMMODITIES_ETF((short) 18),

    /**
     * Others None Of The Above
     */
    OTHERS_NONE_OF_THE_ABOVE((short) 99);

    private static final ProductType[] BY_WIRE = new ProductType[256];

    static {
        for (ProductType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ProductType(short wire) {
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
    public static ProductType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
