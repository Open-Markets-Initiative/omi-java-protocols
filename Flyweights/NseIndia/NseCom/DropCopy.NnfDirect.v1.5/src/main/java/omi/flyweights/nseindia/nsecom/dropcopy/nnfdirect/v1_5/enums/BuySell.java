package omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.enums;

/**
 * Whether the order taking part is a buy or a sell
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BuySell {

    /**
     * Buy Order
     */
    BUY_ORDER((short) 1),

    /**
     * Sell Order
     */
    SELL_ORDER((short) 2);

    private static final BuySell[] VALUES = values();

    private final short wire;

    BuySell(short wire) {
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
    public static BuySell get(short wire) {
        for (BuySell value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
