package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Prior to Business Day (No accrued interest) 2: Prior to Business Day (Accrued interest is added) 3: Post Business Day (No accrued interest) 4: Post Business Day (Accrued interest is added)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrincipalPaymentMethodsOnBankHolidaysTypeCode {

    /**
     * Prior to Business Day (No accrued interest)
     */
    PRIOR_TO_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('1', "Prior to Business Day (No accrued interest)"),

    /**
     * Prior to Business Day (Accrued interest is added)
     */
    PRIOR_TO_BUSINESS_DAY_WITH_ACCRUED_INTEREST('2', "Prior to Business Day (Accrued interest is added)"),

    /**
     * Post Business Day (No accrued interest)
     */
    POST_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('3', "Post Business Day (No accrued interest)"),

    /**
     * Post Business Day (Accrued interest is added)
     */
    POST_BUSINESS_DAY_WITH_ACCRUED_INTEREST('4', "Post Business Day (Accrued interest is added)"),

    /**
     * Principal Payment Methods On Bank Holidays Type Code null sentinel
     */
    NO_VALUE(' ', "Principal Payment Methods On Bank Holidays Type Code null sentinel");

    private final char wire;

    private final String description;

    PrincipalPaymentMethodsOnBankHolidaysTypeCode(char wire, String description) {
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
    public static Optional<PrincipalPaymentMethodsOnBankHolidaysTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(PRIOR_TO_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST);
            case '2' -> Optional.of(PRIOR_TO_BUSINESS_DAY_WITH_ACCRUED_INTEREST);
            case '3' -> Optional.of(POST_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST);
            case '4' -> Optional.of(POST_BUSINESS_DAY_WITH_ACCRUED_INTEREST);
            case ' ' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
