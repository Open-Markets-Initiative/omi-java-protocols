package omi.flyweights.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.enums;

/**
 * ID of multi-leg order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CombOp {

    /**
     * Single Order
     */
    SINGLE_ORDER((short) 0),

    /**
     * Price Spread
     */
    PRICE_SPREAD((short) 1),

    /**
     * Time Spread
     */
    TIME_SPREAD((short) 2),

    /**
     * Straddle
     */
    STRADDLE((short) 3),

    /**
     * Strangle
     */
    STRANGLE((short) 4),

    /**
     * Conversion And Reversals
     */
    CONVERSION_AND_REVERSALS((short) 5);

    private static final CombOp[] BY_WIRE = new CombOp[256];

    static {
        for (CombOp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CombOp(short wire) {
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
    public static CombOp get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
