package omi.flyweights.eurex.t7.xti.fbe.v14_0.enums;

/**
 * Defines the LastCouponDeviationIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastCouponDeviationIndicator {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * Short period
     */
    SHORT_PERIOD((short) 1),

    /**
     * Long period
     */
    LONG_PERIOD((short) 2),

    /**
     * Only one coupon
     */
    ONLY_ONE_COUPON((short) 3),

    /**
     * Short - two interest payments due
     */
    SHORT_TWO_INTEREST_PAYMENTS_DUE((short) 4),

    /**
     * Long - two interest payments due
     */
    LONG_TWO_INTEREST_PAYMENTS_DUE((short) 5),

    /**
     * Perpetual
     */
    PERPETUAL((short) 6),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final LastCouponDeviationIndicator[] BY_WIRE = new LastCouponDeviationIndicator[256];

    static {
        for (LastCouponDeviationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LastCouponDeviationIndicator(short wire) {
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
    public static LastCouponDeviationIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
