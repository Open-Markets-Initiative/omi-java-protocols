package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.enums;

/**
 * Side of Orderbook ID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeSide {

    /**
     * Not Available
     */
    NOT_AVAILABLE((short) 0),

    /**
     * Not Defined
     */
    NOT_DEFINED((short) 1),

    /**
     * Buy Order
     */
    BUY_ORDER((short) 2),

    /**
     * Sell Order
     */
    SELL_ORDER((short) 3);

    private static final TradeSide[] BY_WIRE = new TradeSide[256];

    static {
        for (TradeSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeSide(short wire) {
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
    public static TradeSide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
