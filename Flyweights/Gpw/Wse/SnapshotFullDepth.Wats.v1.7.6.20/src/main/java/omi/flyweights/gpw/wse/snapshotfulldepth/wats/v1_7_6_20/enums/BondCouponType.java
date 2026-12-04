package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * Coupon type for a bond
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BondCouponType {

    /**
     * NotApplicable
     */
    NOT_APPLICABLE((short) 1),

    /**
     * Zero coupon
     */
    ZERO((short) 2),

    /**
     * Fixed coupon
     */
    FIXED((short) 3),

    /**
     * Floating coupon
     */
    FLOATING((short) 4),

    /**
     * Indexed coupon
     */
    INDEXED((short) 5);

    private static final BondCouponType[] BY_WIRE = new BondCouponType[256];

    static {
        for (BondCouponType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BondCouponType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BondCouponType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
