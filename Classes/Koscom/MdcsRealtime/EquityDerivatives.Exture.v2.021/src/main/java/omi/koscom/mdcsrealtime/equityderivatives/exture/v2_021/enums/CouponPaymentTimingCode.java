package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Paid in advance 2: Paid afterwards.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CouponPaymentTimingCode {

    /**
     * Coupon Payment Type Code String 1 null sentinel
     */
    NO_VALUE(' ', "Coupon Payment Type Code String 1 null sentinel"),

    /**
     * Paid in advance
     */
    PAID_IN_ADVANCE('1', "Paid in advance"),

    /**
     * Paid afterwards
     */
    PAID_AFTERWARDS('2', "Paid afterwards");

    private final char wire;

    private final String description;

    CouponPaymentTimingCode(char wire, String description) {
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
    public static Optional<CouponPaymentTimingCode> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NO_VALUE);
            case '1' -> Optional.of(PAID_IN_ADVANCE);
            case '2' -> Optional.of(PAID_AFTERWARDS);
            default -> Optional.empty();
        };
    }
}
