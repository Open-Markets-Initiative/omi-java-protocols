package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * 1: Paid in advance 2: Paid afterwards.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CouponPaymentTimingCode {

    /**
     * Coupon Payment Type Code String 1 null sentinel
     */
    NO_VALUE(' '),

    /**
     * Paid in advance
     */
    PAID_IN_ADVANCE('1'),

    /**
     * Paid afterwards
     */
    PAID_AFTERWARDS('2');

    private static final CouponPaymentTimingCode[] BY_WIRE = new CouponPaymentTimingCode[256];

    static {
        for (CouponPaymentTimingCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CouponPaymentTimingCode(char wire) {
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
    public static CouponPaymentTimingCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
