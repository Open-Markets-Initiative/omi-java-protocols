package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Identifies the financial status of the security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinancialStatusIndicator {

    /**
     * Financial Status Not Applicable
     */
    FINANCIAL_STATUS_NOT_APPLICABLE('0'),

    /**
     * Bankrupt
     */
    BANKRUPT('1'),

    /**
     * Below Continuing Listing Standards
     */
    BELOW_CONTINUING_LISTING_STANDARDS('2'),

    /**
     * Bankrupt And Below Continuing Listing Standards
     */
    BANKRUPT_AND_BELOW_CONTINUING_LISTING_STANDARDS('3'),

    /**
     * Late Filing
     */
    LATE_FILING('4'),

    /**
     * Bankrupt And Late Filing
     */
    BANKRUPT_AND_LATE_FILING('5'),

    /**
     * Below Continuing Listing Standards And Late Filing
     */
    BELOW_CONTINUING_LISTING_STANDARDS_AND_LATE_FILING('6'),

    /**
     * Bankrupt Below Continuing Listing Standards And Late Filing
     */
    BANKRUPT_BELOW_CONTINUING_LISTING_STANDARDS_AND_LATE_FILING('7'),

    /**
     * For Exchange Traded Products
     */
    CREATIONS_SUSPENDED('8'),

    /**
     * For Exchange Traded Products
     */
    REDEMPTIONS_SUSPENDED('9'),

    /**
     * For Exchange Traded Products
     */
    LIQUIDATION('A');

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
