package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * Reporting status of the security.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReportingStatus {

    /**
     * Alternative Reporting Standard.
     */
    ALTERNATIVE_REPORTING_STANDARD('A'),

    /**
     * Bank/Thrift.
     */
    BANK_THRIFT('B'),

    /**
     * SEC Reporting.
     */
    SEC_REPORTING('F'),

    /**
     * International Reporting.
     */
    INTERNATIONAL_REPORTING('G'),

    /**
     * Insurance Company.
     */
    INSURANCE_COMPANY('I'),

    /**
     * No Reporting.
     */
    NO_REPORTING('N'),

    /**
     * Other Reporting Standard.
     */
    OTHER_REPORTING_STANDARD('O'),

    /**
     * FINRA Reporting.
     */
    FINRA_REPORTING('R'),

    /**
     * SEC Reporting - Investment Company.
     */
    SEC_REPORTING_INVESTMENT_COMPANY('V'),

    /**
     * SEC Reporting - Reg A.
     */
    SEC_REPORTING_REG_A('W');

    private static final ReportingStatus[] BY_WIRE = new ReportingStatus[256];

    static {
        for (ReportingStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReportingStatus(char wire) {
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
    public static ReportingStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
