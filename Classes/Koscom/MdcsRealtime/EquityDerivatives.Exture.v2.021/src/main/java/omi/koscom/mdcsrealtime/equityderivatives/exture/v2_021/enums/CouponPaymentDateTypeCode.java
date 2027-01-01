package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CouponPaymentDateTypeCode {

    /**
     * Based On The Date
     */
    BASED_ON_THE_DATE('1', "Based On The Date"),

    /**
     * Based On The Last Date
     */
    BASED_ON_THE_LAST_DATE('2', "Based On The Last Date"),

    /**
     * Coupon Payment Date Type Code null sentinel
     */
    NO_VALUE(' ', "Coupon Payment Date Type Code null sentinel");

    private final char wire;

    private final String description;

    CouponPaymentDateTypeCode(char wire, String description) {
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
    public static Optional<CouponPaymentDateTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(BASED_ON_THE_DATE);
            case '2' -> Optional.of(BASED_ON_THE_LAST_DATE);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
