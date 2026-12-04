package omi.flyweights.nasdaq.nordicequities.totalview.glimpse.v3_00_1.enums;

/**
 * Type of financial product
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FinancialProduct {

    /**
     * Stock
     */
    STOCK((short) 1),

    /**
     * Equity Warrant
     */
    EQUITY_WARRANT((short) 2),

    /**
     * Equity Right
     */
    EQUITY_RIGHT((short) 3),

    /**
     * Bond
     */
    BOND((short) 4),

    /**
     * Lottery Bond Series
     */
    LOTTERY_BOND_SERIES((short) 6),

    /**
     * Convertible
     */
    CONVERTIBLE((short) 7),

    /**
     * Warrant
     */
    WARRANT((short) 8),

    /**
     * Unit Trust Certificate
     */
    UNIT_TRUST_CERTIFICATE((short) 11),

    /**
     * Index Fund Unit
     */
    INDEX_FUND_UNIT((short) 12);

    private static final FinancialProduct[] BY_WIRE = new FinancialProduct[256];

    static {
        for (FinancialProduct value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FinancialProduct(short wire) {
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
    public static FinancialProduct get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
