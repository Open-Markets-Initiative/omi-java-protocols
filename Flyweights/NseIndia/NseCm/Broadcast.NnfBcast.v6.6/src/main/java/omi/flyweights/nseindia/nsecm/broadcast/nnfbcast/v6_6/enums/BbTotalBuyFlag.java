package omi.flyweights.nseindia.nsecm.broadcast.nnfbcast.v6_6.enums;

/**
 * Whether there is a buyback or market maker order on the buy side.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BbTotalBuyFlag {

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

    private static final BbTotalBuyFlag[] VALUES = values();

    private final short wire;

    BbTotalBuyFlag(short wire) {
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
    public static BbTotalBuyFlag get(short wire) {
        for (BbTotalBuyFlag value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
