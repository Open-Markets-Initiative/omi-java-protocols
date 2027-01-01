package omi.flyweights.nyse.nyseequities.bqt.xdp.v1_7_a.enums;

/**
 * ID of the Originating Market
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MarketId {

    /**
     * NYSE Group (BQT)
     */
    NYSE_GROUP_BQT(0),

    /**
     * NYSE
     */
    NYSE(1),

    /**
     * NYSE Arca
     */
    NYSE_ARCA(3),

    /**
     * NYSE MKT
     */
    NYSE_MKT(9);

    private static final MarketId[] VALUES = values();

    private final int wire;

    MarketId(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarketId get(int wire) {
        for (MarketId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
