package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_6.enums;

/**
 * Currently set to zero.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BbTotalSellFlag {

    /**
     * No Buyback Order And No Market Maker Order
     */
    NO_BUYBACK_ORDER_AND_NO_MARKET_MAKER_ORDER((short) 0),

    /**
     * Buyback Order
     */
    BUYBACK_ORDER((short) 1),

    /**
     * Market Maker Order
     */
    MARKET_MAKER_ORDER((short) 2),

    /**
     * Buyback Order And Market Maker Order
     */
    BUYBACK_ORDER_AND_MARKET_MAKER_ORDER((short) 3);

    private static final BbTotalSellFlag[] VALUES = values();

    private final short wire;

    BbTotalSellFlag(short wire) {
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
    public static BbTotalSellFlag get(short wire) {
        for (BbTotalSellFlag value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
