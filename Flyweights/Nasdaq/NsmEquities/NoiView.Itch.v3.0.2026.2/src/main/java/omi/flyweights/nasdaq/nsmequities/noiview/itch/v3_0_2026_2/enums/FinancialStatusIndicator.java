package omi.flyweights.nasdaq.nsmequities.noiview.itch.v3_0_2026_2.enums;

/**
 * Nasdaq-listed compliance status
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
     * Issuer is not deficient, delinquent, or bankrupt
     */
    NORMAL('N'),

    /**
     * Non-Nasdaq-listed; refer to SIAC feeds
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
