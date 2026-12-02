package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_2_2013.enums;

/**
 * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialStatusIndicator {

    /**
     * Normal (Default): Issuer Is NOT Deficient, Delinquent, or Bankrupt
     */
    NORMAL('N'),

    /**
     * Deficient
     */
    DEFICIENT('D'),

    /**
     * Delinquent
     */
    DELINQUENT('E'),

    /**
     * Bankrupt
     */
    BANKRUPT('Q'),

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
    DEFICIENT_DELINQUENT_AND_BANKRUPT('K'),

    /**
     * Suspended
     */
    SUSPENDED('S'),

    /**
     * Company is in compliance with NASDAQ listing standards OR Issue is listed on NYSE, NYSE MKT, NYSE Arca, BATS or regional exchange (not NASDAQ)
     */
    IN_COMPLIANCE_OR_NOT_LISTED(' ');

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
