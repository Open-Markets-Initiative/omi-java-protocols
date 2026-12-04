package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_38.enums;

/**
 * paymentFrequency
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PaymentFrequency {

    /**
     * Annual
     */
    ANNUAL((short) 1),

    /**
     * Semi_Annual
     */
    SEMI_ANNUAL((short) 2),

    /**
     * Quarterly
     */
    QUARTERLY((short) 3),

    /**
     * Monthly
     */
    MONTHLY((short) 4),

    /**
     * Bi_Monthly
     */
    BI_MONTHLY((short) 5),

    /**
     * Daily
     */
    DAILY((short) 6),

    /**
     * Migration_NA
     */
    MIGRATION_NA((short) 7),

    /**
     * Other
     */
    OTHER((short) 8),

    /**
     * No_Coupon
     */
    NO_COUPON((short) 9),

    /**
     * At_Maturity
     */
    AT_MATURITY((short) 10),

    /**
     * Triannual
     */
    TRIANNUAL((short) 11),

    /**
     * Capitalization
     */
    CAPITALIZATION((short) 12),

    /**
     * IMM_Dates
     */
    IMM_DATES((short) 13),

    /**
     * Bimestrial
     */
    BIMESTRIAL((short) 14),

    /**
     * Weekly
     */
    WEEKLY((short) 15),

    /**
     * paymentFrequency
     */
    NO_VALUE((short) 255);

    private static final PaymentFrequency[] BY_WIRE = new PaymentFrequency[256];

    static {
        for (PaymentFrequency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PaymentFrequency(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PaymentFrequency get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
