package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: Prior to Business Day (No accrued interest) 2: Prior to Business Day (Accrued interest is added) 3: Post Business Day (No accrued interest) 4: Post Business Day (Accrued interest is added)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrincipalPaymentMethodsOnBankHolidaysTypeCode {

    /**
     * Prior to Business Day (No accrued interest)
     */
    PRIOR_TO_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('1'),

    /**
     * Prior to Business Day (Accrued interest is added)
     */
    PRIOR_TO_BUSINESS_DAY_WITH_ACCRUED_INTEREST('2'),

    /**
     * Post Business Day (No accrued interest)
     */
    POST_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('3'),

    /**
     * Post Business Day (Accrued interest is added)
     */
    POST_BUSINESS_DAY_WITH_ACCRUED_INTEREST('4'),

    /**
     * Principal Payment Methods On Bank Holidays Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final PrincipalPaymentMethodsOnBankHolidaysTypeCode[] BY_WIRE = new PrincipalPaymentMethodsOnBankHolidaysTypeCode[256];

    static {
        for (PrincipalPaymentMethodsOnBankHolidaysTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrincipalPaymentMethodsOnBankHolidaysTypeCode(char wire) {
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
    public static PrincipalPaymentMethodsOnBankHolidaysTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
