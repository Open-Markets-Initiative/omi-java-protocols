package omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.enums;

/**
 * OUCH order type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OuchOrderType {

    /**
     * Limit order
     */
    LIMIT_ORDER('Y'),

    /**
     * Centre Point order (mid-point only)
     */
    CENTRE_POINT_ORDER_MID_POINT_ONLY('N'),

    /**
     * Centre Point order (dark limit order)
     */
    CENTRE_POINT_ORDER_DARK_LIMIT_ORDER('D'),

    /**
     * Sweep order (can be dual-posted if entered price is at half-tick)
     */
    SWEEP_ORDER('S'),

    /**
     * Dual-posted Sweep order (mid-tick flag enabled)
     */
    DUAL_POSTED_SWEEP_ORDER('P'),

    /**
     * Centre Point Block order (mid-point only) with single fill MAQ
     */
    CENTRE_POINT_BLOCK_ORDER_WITH_SINGLE_FILL_MAQ('B'),

    /**
     * Centre Point order (dark limit order) with single fill MAQ
     */
    CENTRE_POINT_ORDER_WITH_SINGLE_FILL_MAQ('F'),

    /**
     * Limit Sweep order (can be dual-posted if entered price is at half-tick) with single fill MAQ
     */
    LIMIT_SWEEP_ORDER_WITH_SINGLE_FILL_MAQ('T'),

    /**
     * Any Price Block order
     */
    ANY_PRICE_BLOCK_ORDER('C'),

    /**
     * Any Price Block order with single fill MAQ.
     */
    ANY_PRICE_BLOCK_ORDER_WITH_SINGLE_FILL_MAQ('E');

    private static final OuchOrderType[] BY_WIRE = new OuchOrderType[256];

    static {
        for (OuchOrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OuchOrderType(char wire) {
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
    public static OuchOrderType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
