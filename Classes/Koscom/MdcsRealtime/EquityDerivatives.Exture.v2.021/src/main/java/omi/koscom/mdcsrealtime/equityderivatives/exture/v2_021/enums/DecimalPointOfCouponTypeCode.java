package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: No 1: Floor 2: Ceiling 3: Rounding up.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DecimalPointOfCouponTypeCode {

    /**
     * No
     */
    NO_ROUNDING('0', "No"),

    /**
     * Floor
     */
    FLOOR('1', "Floor"),

    /**
     * Ceiling
     */
    CEILING('2', "Ceiling"),

    /**
     * Rounding Up
     */
    ROUNDING_UP('3', "Rounding Up"),

    /**
     * Decimal Point Of Coupon Type Code null sentinel
     */
    NO_VALUE(' ', "Decimal Point Of Coupon Type Code null sentinel");

    private final char wire;

    private final String description;

    DecimalPointOfCouponTypeCode(char wire, String description) {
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
    public static Optional<DecimalPointOfCouponTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NO_ROUNDING);
            case '1' -> Optional.of(FLOOR);
            case '2' -> Optional.of(CEILING);
            case '3' -> Optional.of(ROUNDING_UP);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
