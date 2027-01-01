package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums;

/**
 * Indicates the Loan・margin flag.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LoanMarginFlag {

    /**
     * Loan Issue
     */
    LOAN_ISSUE('1'),

    /**
     * Margin Transaction Issue
     */
    MARGIN_TRANSACTION_ISSUE('2'),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE('0');

    private static final LoanMarginFlag[] BY_WIRE = new LoanMarginFlag[256];

    static {
        for (LoanMarginFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LoanMarginFlag(char wire) {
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
    public static LoanMarginFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
