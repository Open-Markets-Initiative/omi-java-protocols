package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

/**
 * Whether the order is a buy or a sell
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BuySellIndicator {

    /**
     * Buy Order
     */
    BUY_ORDER((short) 1),

    /**
     * Sell Order
     */
    SELL_ORDER((short) 2);

    private static final BuySellIndicator[] VALUES = values();

    private final short wire;

    BuySellIndicator(short wire) {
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
    public static BuySellIndicator get(short wire) {
        for (BuySellIndicator value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
