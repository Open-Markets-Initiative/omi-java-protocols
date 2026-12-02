package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums;

/**
 * Identifies the security class for the issue as assigned by Nasdaq.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IssueClassification {

    /**
     * American Depositary Share
     */
    AMERICAN_DEPOSITARY_SHARE('A'),

    /**
     * Bond
     */
    BOND('B'),

    /**
     * Common Stock
     */
    COMMON('C'),

    /**
     * Depository Receipt
     */
    DEPOSITORY('F'),

    /**
     * Sec 144A
     */
    SEC_144A('I'),

    /**
     * Limited Partnership
     */
    LIMITED('L'),

    /**
     * Notes
     */
    NOTES('N'),

    /**
     * Ordinary Share
     */
    ORDINARY_SHARE('O'),

    /**
     * Preferred Stock
     */
    PREFERRED('P'),

    /**
     * Other Securities
     */
    OTHER('Q'),

    /**
     * Right
     */
    RIGHT('R'),

    /**
     * Shares of Beneficial Interest
     */
    SHARES('S'),

    /**
     * Convertible Debenture
     */
    CONVERTIBLE('T'),

    /**
     * Unit
     */
    UNIT('U'),

    /**
     * Units/Benif Int
     */
    UNITS_BENIF_INT('V'),

    /**
     * Warrant
     */
    WARRANT('W');

    private static final IssueClassification[] BY_WIRE = new IssueClassification[256];

    static {
        for (IssueClassification value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IssueClassification(char wire) {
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
    public static IssueClassification get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
