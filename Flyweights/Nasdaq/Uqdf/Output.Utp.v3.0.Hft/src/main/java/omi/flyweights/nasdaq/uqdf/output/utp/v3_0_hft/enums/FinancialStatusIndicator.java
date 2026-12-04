package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * Financial Status Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialStatusIndicator {

    /**
     * Creations Andor Redemptions Suspended For Exchange Traded Product
     */
    CREATIONS_ANDOR_REDEMPTIONS_SUSPENDED_FOR_EXCHANGE_TRADED_PRODUCT('C'),

    /**
     * Deficient Issuer Failed To Meet Nasdaq Continued Listing Requirements
     */
    DEFICIENT_ISSUER_FAILED_TO_MEET_NASDAQ_CONTINUED_LISTING_REQUIREMENTS('D'),

    /**
     * Delinquent Issuer Missed Regulatory Filing Deadline
     */
    DELINQUENT_ISSUER_MISSED_REGULATORY_FILING_DEADLINE('E'),

    /**
     * Bankrupt Issuer Has Filed For Bankruptcy
     */
    BANKRUPT_ISSUER_HAS_FILED_FOR_BANKRUPTCY('Q'),

    /**
     * Normal Default Issuer Is Not Deficient Delinquent Or Bankrupt
     */
    NORMAL_DEFAULT_ISSUER_IS_NOT_DEFICIENT_DELINQUENT_OR_BANKRUPT('N'),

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
