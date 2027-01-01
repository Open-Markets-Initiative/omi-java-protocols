package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PreIssueSaleCouponPaymentTypeCode {

    /**
     * At Sales
     */
    AT_SALES('1', "At Sales"),

    /**
     * At 1 St Coupon Payment
     */
    AT_1_ST_COUPON_PAYMENT('2', "At 1 St Coupon Payment"),

    /**
     * At Maturity
     */
    AT_MATURITY('3', "At Maturity"),

    /**
     * At Sales Ktb Types
     */
    AT_SALES_KTB_TYPES('4', "At Sales Ktb Types"),

    /**
     * Pre Issue Sale Coupon Payment Type Code null sentinel
     */
    NO_VALUE(' ', "Pre Issue Sale Coupon Payment Type Code null sentinel");

    private final char wire;

    private final String description;

    PreIssueSaleCouponPaymentTypeCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<PreIssueSaleCouponPaymentTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(AT_SALES);
            case '2' -> Optional.of(AT_1_ST_COUPON_PAYMENT);
            case '3' -> Optional.of(AT_MATURITY);
            case '4' -> Optional.of(AT_SALES_KTB_TYPES);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
