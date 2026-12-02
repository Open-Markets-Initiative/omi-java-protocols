package omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.enums;

/**
 * Type of Security used by Arca, National and American
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityType {

    /**
     * ADR
     */
    ADR('A'),

    /**
     * COMMON STOCK
     */
    COMMON_STOCK('C'),

    /**
     * DEBENTURES
     */
    DEBENTURES('D'),

    /**
     * ETF
     */
    ETF('E'),

    /**
     * FOREIGN
     */
    FOREIGN('F'),

    /**
     * US DEPOSITARY SHARES
     */
    US_DEPOSITARY_SHARES('H'),

    /**
     * UNITS
     */
    UNITS('I'),

    /**
     * INDEX LINKED NOTES
     */
    INDEX_LINKED_NOTES('L'),

    /**
     * MISC/LIQUID TRUST
     */
    MISCLIQUID_TRUST('M'),

    /**
     * ORDINARY SHARES
     */
    ORDINARY_SHARES('O'),

    /**
     * PREFERRED STOCK
     */
    PREFERRED_STOCK('P'),

    /**
     * RIGHTS
     */
    RIGHTS('R'),

    /**
     * SHARES OF BENEFICIARY INTEREST
     */
    SHARES_OF_BENEFICIARY_INTEREST('S'),

    /**
     * TEST
     */
    TEST('T'),

    /**
     * Closed End Fund
     */
    CLOSED_END_FUND('U'),

    /**
     * WARRANT
     */
    WARRANT('W');

    private static final SecurityType[] BY_WIRE = new SecurityType[256];

    static {
        for (SecurityType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityType(char wire) {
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
    public static SecurityType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
