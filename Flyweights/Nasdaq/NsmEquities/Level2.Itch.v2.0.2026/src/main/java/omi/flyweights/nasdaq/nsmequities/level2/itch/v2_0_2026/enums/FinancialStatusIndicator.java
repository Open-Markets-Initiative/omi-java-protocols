package omi.flyweights.nasdaq.nsmequities.level2.itch.v2_0_2026.enums;

/**
 * For Nasdaq-listed issues, indicates when a firm is not in compliance with Nasdaq continued listing requirements
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialStatusIndicator {

    /**
     * Nasdaq-Listed Instrument
     */
    DEFICIENT('D'),

    /**
     * Nasdaq-Listed Instrument
     */
    DELINQUENT('E'),

    /**
     * Nasdaq-Listed Instrument
     */
    BANKRUPT('Q'),

    /**
     * Nasdaq-Listed Instrument
     */
    SUSPENDED('S'),

    /**
     * Nasdaq-Listed Instrument
     */
    DEFICIENT_AND_BANKRUPT('G'),

    /**
     * Nasdaq-Listed Instrument
     */
    DEFICIENT_AND_DELINQUENT('H'),

    /**
     * Nasdaq-Listed Instrument
     */
    DELINQUENT_AND_BANKRUPT('J'),

    /**
     * Nasdaq-Listed Instrument
     */
    DEFICIENT_DELINQUENT_AND_BANKRUPT('K'),

    /**
     * Nasdaq-Listed Instrument
     */
    CREATIONS_ANDOR_REDEMPTIONS_SUSPENDED_FOR_EXCHANGE_TRADED_PRODUCT('C'),

    /**
     * Issuer is not Deficient, Delinquent, or Bankrupt
     */
    NORMAL('N'),

    /**
     * Company is in compliance, if Nasdaq-listed issue
     */
    IN_COMPLIANCE(' ');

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
