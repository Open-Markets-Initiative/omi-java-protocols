package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

/**
 * Type of security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityType {

    /**
     * International Equity
     */
    INTERNATIONAL_EQUITY((short) 1),

    /**
     * Convertible Bond
     */
    CONVERTIBLE_BOND((short) 4),

    /**
     * Right
     */
    RIGHT((short) 5),

    /**
     * Bonds
     */
    BONDS((short) 39),

    /**
     * Covered Warrants
     */
    COVERED_WARRANTS((short) 43),

    /**
     * Debenture
     */
    DEBENTURE((short) 44),

    /**
     * Uk Equity
     */
    UK_EQUITY((short) 45),

    /**
     * Deposit Receipts
     */
    DEPOSIT_RECEIPTS((short) 46),

    /**
     * Equity Warrants
     */
    EQUITY_WARRANTS((short) 47),

    /**
     * Foreign Government Bonds
     */
    FOREIGN_GOVERNMENT_BONDS((short) 48),

    /**
     * Gilts
     */
    GILTS((short) 53),

    /**
     * Loan Stock
     */
    LOAN_STOCK((short) 56),

    /**
     * Medium Term Loans
     */
    MEDIUM_TERM_LOANS((short) 57),

    /**
     * Preference Shares
     */
    PREFERENCE_SHARES((short) 64),

    /**
     * Package Units
     */
    PACKAGE_UNITS((short) 66),

    /**
     * Structured Products
     */
    STRUCTURED_PRODUCTS((short) 69);

    private static final SecurityType[] BY_WIRE = new SecurityType[256];

    static {
        for (SecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecurityType(short wire) {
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
    public static SecurityType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
