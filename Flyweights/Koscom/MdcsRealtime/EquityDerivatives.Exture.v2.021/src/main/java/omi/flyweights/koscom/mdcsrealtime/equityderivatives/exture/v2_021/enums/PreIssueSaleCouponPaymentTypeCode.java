package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * A method of paying an interest during the period from sale date to issue date when pre-sale occurs before issue date. 1: At sales 2: At 1st coupon payment 3. At maturity 4. At sales (KTB Types).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PreIssueSaleCouponPaymentTypeCode {

    /**
     * At Sales
     */
    AT_SALES('1'),

    /**
     * At 1 St Coupon Payment
     */
    AT_1_ST_COUPON_PAYMENT('2'),

    /**
     * At Maturity
     */
    AT_MATURITY('3'),

    /**
     * At Sales Ktb Types
     */
    AT_SALES_KTB_TYPES('4'),

    /**
     * Pre Issue Sale Coupon Payment Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final PreIssueSaleCouponPaymentTypeCode[] BY_WIRE = new PreIssueSaleCouponPaymentTypeCode[256];

    static {
        for (PreIssueSaleCouponPaymentTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PreIssueSaleCouponPaymentTypeCode(char wire) {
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
    public static PreIssueSaleCouponPaymentTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
