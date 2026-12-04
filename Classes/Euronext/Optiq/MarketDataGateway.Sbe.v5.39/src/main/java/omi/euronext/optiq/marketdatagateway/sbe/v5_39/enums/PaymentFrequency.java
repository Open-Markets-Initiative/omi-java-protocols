package omi.euronext.optiq.marketdatagateway.sbe.v5_39.enums;

import java.util.Optional;

/**
 * paymentFrequency
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PaymentFrequency {

    /**
     * Annual
     */
    ANNUAL((short) 1, "Annual"),

    /**
     * Semi_Annual
     */
    SEMI_ANNUAL((short) 2, "Semi_Annual"),

    /**
     * Quarterly
     */
    QUARTERLY((short) 3, "Quarterly"),

    /**
     * Monthly
     */
    MONTHLY((short) 4, "Monthly"),

    /**
     * Bi_Monthly
     */
    BI_MONTHLY((short) 5, "Bi_Monthly"),

    /**
     * Daily
     */
    DAILY((short) 6, "Daily"),

    /**
     * Migration_NA
     */
    MIGRATION_NA((short) 7, "Migration_NA"),

    /**
     * Other
     */
    OTHER((short) 8, "Other"),

    /**
     * No_Coupon
     */
    NO_COUPON((short) 9, "No_Coupon"),

    /**
     * At_Maturity
     */
    AT_MATURITY((short) 10, "At_Maturity"),

    /**
     * Triannual
     */
    TRIANNUAL((short) 11, "Triannual"),

    /**
     * Capitalization
     */
    CAPITALIZATION((short) 12, "Capitalization"),

    /**
     * IMM_Dates
     */
    IMM_DATES((short) 13, "IMM_Dates"),

    /**
     * Bimestrial
     */
    BIMESTRIAL((short) 14, "Bimestrial"),

    /**
     * Weekly
     */
    WEEKLY((short) 15, "Weekly"),

    /**
     * paymentFrequency
     */
    NO_VALUE((short) 255, "paymentFrequency");

    private final short wire;

    private final String description;

    PaymentFrequency(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<PaymentFrequency> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ANNUAL);
            case 2 -> Optional.of(SEMI_ANNUAL);
            case 3 -> Optional.of(QUARTERLY);
            case 4 -> Optional.of(MONTHLY);
            case 5 -> Optional.of(BI_MONTHLY);
            case 6 -> Optional.of(DAILY);
            case 7 -> Optional.of(MIGRATION_NA);
            case 8 -> Optional.of(OTHER);
            case 9 -> Optional.of(NO_COUPON);
            case 10 -> Optional.of(AT_MATURITY);
            case 11 -> Optional.of(TRIANNUAL);
            case 12 -> Optional.of(CAPITALIZATION);
            case 13 -> Optional.of(IMM_DATES);
            case 14 -> Optional.of(BIMESTRIAL);
            case 15 -> Optional.of(WEEKLY);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
