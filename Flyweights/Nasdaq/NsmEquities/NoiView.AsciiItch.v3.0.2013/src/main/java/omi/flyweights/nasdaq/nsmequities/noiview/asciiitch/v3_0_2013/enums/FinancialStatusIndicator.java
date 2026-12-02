package omi.flyweights.nasdaq.nsmequities.noiview.asciiitch.v3_0_2013.enums;

/**
 * Indicates when a firm is not in compliance with NASDAQ continued listing requirements.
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
     * Deficient And Bankrupt
     */
    DEFICIENT_AND_BANKRUPT('G'),

    /**
     * Deficient And Delinquent
     */
    DEFICIENT_AND_DELINQUENT('H'),

    /**
     * Delinquent And Bankrupt
     */
    DELINQUENT_AND_BANKRUPT('J'),

    /**
     * Deficient Delinquent And Bankrupt
     */
    DEFICIENT_DELINQUENT_AND_BANKRUPT('K'),

    /**
     * Creations Andor Redemptions Suspended For Exchange Traded Product
     */
    CREATIONS_ANDOR_REDEMPTIONS_SUSPENDED_FOR_EXCHANGE_TRADED_PRODUCT('C'),

    /**
     * Normal Default Issuer Is Not Deficient Delinquent Or Bankrupt
     */
    NORMAL_DEFAULT_ISSUER_IS_NOT_DEFICIENT_DELINQUENT_OR_BANKRUPT('N'),

    /**
     * Firms should refer to SIAC feeds for code if needed.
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
