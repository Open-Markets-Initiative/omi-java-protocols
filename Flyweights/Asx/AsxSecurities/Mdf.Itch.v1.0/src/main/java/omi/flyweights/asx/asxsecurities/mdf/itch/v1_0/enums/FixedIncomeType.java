package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Type of fixed income security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FixedIncomeType {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Bill
     */
    BILL((short) 1),

    /**
     * Bond
     */
    BOND((short) 2),

    /**
     * Index Linked Bonds
     */
    INDEX_LINKED_BONDS((short) 3),

    /**
     * Bond Floating
     */
    BOND_FLOATING((short) 4),

    /**
     * Lottery Bond
     */
    LOTTERY_BOND((short) 5),

    /**
     * Convertible Bond
     */
    CONVERTIBLE_BOND((short) 6),

    /**
     * Structured Bond
     */
    STRUCTURED_BOND((short) 7),

    /**
     * Fixing
     */
    FIXING((short) 8),

    /**
     * Credit Certificates
     */
    CREDIT_CERTIFICATES((short) 9);

    private static final FixedIncomeType[] BY_WIRE = new FixedIncomeType[256];

    static {
        for (FixedIncomeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FixedIncomeType(short wire) {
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
    public static FixedIncomeType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
