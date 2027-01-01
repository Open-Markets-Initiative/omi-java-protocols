package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Whether the order is a buy or a sell; for SLBM buy is borrow and sell is lend
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BuySell {

    /**
     * Buy order
     */
    BUY((short) 1),

    /**
     * Sell order
     */
    SELL((short) 2);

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
