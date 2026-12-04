package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.enums;

/**
 * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialStatusIndicator {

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
     * Suspended
     */
    SUSPENDED('S'),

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
     * Deficient, Delinquent and Bankrupt
     */
    DEFICIENT_DELINQUENT_AND_BANKRUPT('K'),

    /**
     * Creations and/or Redemptions Suspended for Exchange Traded Product
     */
    CREATIONS_ANDOR_REDEMPTIONS_SUSPENDED_FOR_EXCHANGE_TRADED_PRODUCT('C'),

    /**
     * Normal (Default): Issuer Is NOT Deficient, Delinquent, or Bankrupt
     */
    NORMAL('N'),

    /**
     * Not available. Firms should refer to SIAC feeds for code if needed.
     */
    NOT_AVAILABLE(' ');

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
