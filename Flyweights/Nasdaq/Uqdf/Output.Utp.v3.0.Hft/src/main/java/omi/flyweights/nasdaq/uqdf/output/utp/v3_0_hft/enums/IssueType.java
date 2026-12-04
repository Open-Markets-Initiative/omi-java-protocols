package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * Issue Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IssueType {

    /**
     * American Depository Receipt
     */
    AMERICAN_DEPOSITORY_RECEIPT('A'),

    /**
     * Bond
     */
    BOND('B'),

    /**
     * Common Stock
     */
    COMMON_STOCK('C'),

    /**
     * Depository Receipt
     */
    DEPOSITORY_RECEIPT('F'),

    /**
     * Sec 144 A
     */
    SEC_144A('I'),

    /**
     * Limited Partnership
     */
    LIMITED_PARTNERSHIP('L'),

    /**
     * Note
     */
    NOTE('N'),

    /**
     * Ordinary Shares
     */
    ORDINARY_SHARES('O'),

    /**
     * Preferred Stock
     */
    PREFERRED_STOCK('P'),

    /**
     * Other Securities
     */
    OTHER_SECURITIES('Q'),

    /**
     * Rights
     */
    RIGHTS('R'),

    /**
     * Shares Of Beneficial Interest
     */
    SHARES_OF_BENEFICIAL_INTEREST('S'),

    /**
     * Convertible Debenture
     */
    CONVERTIBLE_DEBENTURE('T'),

    /**
     * Unit
     */
    UNIT('U'),

    /**
     * Units Of Beneficial Interest
     */
    UNITS_OF_BENEFICIAL_INTEREST('V'),

    /**
     * Warrant
     */
    WARRANT('W');

    private static final IssueType[] BY_WIRE = new IssueType[256];

    static {
        for (IssueType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IssueType(char wire) {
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
    public static IssueType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
