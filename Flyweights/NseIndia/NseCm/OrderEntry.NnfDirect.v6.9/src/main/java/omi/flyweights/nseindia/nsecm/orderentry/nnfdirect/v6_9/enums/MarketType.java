package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_9.enums;

/**
 * This field should contain the value to denote the type of market, • ‘1’ for Normal Market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Normal Market
     */
    NORMAL_MARKET((short) 1),

    /**
     * Odd Lot Market
     */
    ODD_LOT_MARKET((short) 2),

    /**
     * Spot Market
     */
    SPOT_MARKET((short) 3),

    /**
     * Auction Market
     */
    AUCTION_MARKET((short) 4),

    /**
     * Call auction1 Market
     */
    CALL_AUCTION_1_MARKET((short) 5),

    /**
     * Call auction2 Market
     */
    CALL_AUCTION_2_MARKET((short) 6);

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
