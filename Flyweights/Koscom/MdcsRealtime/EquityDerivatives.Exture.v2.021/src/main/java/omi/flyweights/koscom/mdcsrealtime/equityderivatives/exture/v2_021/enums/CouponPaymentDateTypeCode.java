package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CouponPaymentDateTypeCode {

    /**
     * Based On The Date
     */
    BASED_ON_THE_DATE('1'),

    /**
     * Based On The Last Date
     */
    BASED_ON_THE_LAST_DATE('2'),

    /**
     * Coupon Payment Date Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final CouponPaymentDateTypeCode[] BY_WIRE = new CouponPaymentDateTypeCode[256];

    static {
        for (CouponPaymentDateTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CouponPaymentDateTypeCode(char wire) {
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
    public static CouponPaymentDateTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
