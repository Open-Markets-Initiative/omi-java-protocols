package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Previous Business Day (No accrued interest when coupon paid on the next business day) 2: Previous Business Day (Accrued interest applied when coupon paid on the next business day) 3: Next Busines
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CouponPaymentDecisionCodeForBankHolidays {

    /**
     * Previous Business Day (No accrued interest when coupon paid on the next business day)
     */
    PREVIOUS_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('1', "Previous Business Day (No accrued interest when coupon paid on the next business day)"),

    /**
     * Previous Business Day (Accrued interest applied when coupon paid on the next business day)
     */
    PREVIOUS_BUSINESS_DAY_WITH_ACCRUED_INTEREST('2', "Previous Business Day (Accrued interest applied when coupon paid on the next business day)"),

    /**
     * Next Business Day (No accrued interest)
     */
    NEXT_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('3', "Next Business Day (No accrued interest)"),

    /**
     * Next Business Day (Accrued interest applied)
     */
    NEXT_BUSINESS_DAY_WITH_ACCRUED_INTEREST('4', "Next Business Day (Accrued interest applied)"),

    /**
     * Coupon Payment Decision Code For Bank Holidays null sentinel
     */
    NO_VALUE(' ', "Coupon Payment Decision Code For Bank Holidays null sentinel");

    private final char wire;

    private final String description;

    CouponPaymentDecisionCodeForBankHolidays(char wire, String description) {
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
    public static Optional<CouponPaymentDecisionCodeForBankHolidays> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(PREVIOUS_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST);
            case '2' -> Optional.of(PREVIOUS_BUSINESS_DAY_WITH_ACCRUED_INTEREST);
            case '3' -> Optional.of(NEXT_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST);
            case '4' -> Optional.of(NEXT_BUSINESS_DAY_WITH_ACCRUED_INTEREST);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
