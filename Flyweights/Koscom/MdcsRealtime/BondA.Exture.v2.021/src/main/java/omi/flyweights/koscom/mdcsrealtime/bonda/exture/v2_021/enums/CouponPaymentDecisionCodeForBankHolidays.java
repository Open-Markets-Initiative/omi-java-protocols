package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * 1: Previous Business Day (No accrued interest when coupon paid on the next business day) 2: Previous Business Day (Accrued interest applied when coupon paid on the next business day) 3: Next Busines
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CouponPaymentDecisionCodeForBankHolidays {

    /**
     * Previous Business Day (No accrued interest when coupon paid on the next business day)
     */
    PREVIOUS_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('1'),

    /**
     * Previous Business Day (Accrued interest applied when coupon paid on the next business day)
     */
    PREVIOUS_BUSINESS_DAY_WITH_ACCRUED_INTEREST('2'),

    /**
     * Next Business Day (No accrued interest)
     */
    NEXT_BUSINESS_DAY_WITHOUT_ACCRUED_INTEREST('3'),

    /**
     * Next Business Day (Accrued interest applied)
     */
    NEXT_BUSINESS_DAY_WITH_ACCRUED_INTEREST('4'),

    /**
     * Coupon Payment Decision Code For Bank Holidays null sentinel
     */
    NO_VALUE(' ');

    private static final CouponPaymentDecisionCodeForBankHolidays[] BY_WIRE = new CouponPaymentDecisionCodeForBankHolidays[256];

    static {
        for (CouponPaymentDecisionCodeForBankHolidays value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CouponPaymentDecisionCodeForBankHolidays(char wire) {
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
    public static CouponPaymentDecisionCodeForBankHolidays get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
