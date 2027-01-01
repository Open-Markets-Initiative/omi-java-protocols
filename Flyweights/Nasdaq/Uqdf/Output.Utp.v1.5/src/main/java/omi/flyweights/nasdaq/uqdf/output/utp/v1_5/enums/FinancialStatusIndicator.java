package omi.flyweights.nasdaq.uqdf.output.utp.v1_5.enums;

/**
 * Financial Status Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialStatusIndicator {

    /**
     * Creations and or Redemptions Suspended for Exchange Traded Product
     */
    CREATIONS_AND_OR_REDEMPTIONS_SUSPENDED('C'),

    /**
     * Deficient Issuer Failed to Meet NASDAQ Continued Listing Requirements
     */
    DEFICIENT('D'),

    /**
     * Issuer Missed Regulatory Filing Deadline
     */
    DELINQUENT('E'),

    /**
     * Issuer Has Filed for Bankruptcy
     */
    BANKRUPT('Q'),

    /**
     * Issuer Is NOT Deficient, Delinquent, or Bankrupt.
     */
    NORMAL('N'),

    /**
     * Deficient and Bankrupt
     */
    DEFICIENT_AND_BANKRUPT('G'),

    /**
     * Deficient and Delinquent
     */
    DEFICIENT_AND_DELINQUENT('H'),

    /**
     * Delinquent and Bankrupt
     */
    DELINQUENT_AND_BANKRUPT('J'),

    /**
     * Deficient, Delinquent, and Bankrupt
     */
    DEFICIENT_DELINQUENT_AND_BANKRUPT('K');

    private static final FinancialStatusIndicator[] BY_WIRE = new FinancialStatusIndicator[256];

    static {
        for (FinancialStatusIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinancialStatusIndicator(char wire) {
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
    public static FinancialStatusIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
