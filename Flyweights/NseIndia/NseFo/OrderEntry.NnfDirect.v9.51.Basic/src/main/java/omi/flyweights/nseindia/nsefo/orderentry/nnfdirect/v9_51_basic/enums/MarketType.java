package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

/**
 * Market the contract trades in
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Normal Market
     */
    NORMAL_MARKET((short) 1),

    /**
     * Not used
     */
    ODD_LOT_MARKET((short) 2),

    /**
     * Not used
     */
    SPOT_MARKET((short) 3),

    /**
     * Not used
     */
    AUCTION_MARKET((short) 4);

    private static final MarketType[] VALUES = values();

    private final short wire;

    MarketType(short wire) {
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
    public static MarketType get(short wire) {
        for (MarketType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
