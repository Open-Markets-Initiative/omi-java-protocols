package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * 0: No 1: Floor 2: Ceiling 3: Rounding up.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DecimalPointOfCouponTypeCode {

    /**
     * No
     */
    NO_ROUNDING('0'),

    /**
     * Floor
     */
    FLOOR('1'),

    /**
     * Ceiling
     */
    CEILING('2'),

    /**
     * Rounding Up
     */
    ROUNDING_UP('3'),

    /**
     * Decimal Point Of Coupon Type Code null sentinel
     */
    NO_VALUE(' ');

    private static final DecimalPointOfCouponTypeCode[] BY_WIRE = new DecimalPointOfCouponTypeCode[256];

    static {
        for (DecimalPointOfCouponTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DecimalPointOfCouponTypeCode(char wire) {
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
    public static DecimalPointOfCouponTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
