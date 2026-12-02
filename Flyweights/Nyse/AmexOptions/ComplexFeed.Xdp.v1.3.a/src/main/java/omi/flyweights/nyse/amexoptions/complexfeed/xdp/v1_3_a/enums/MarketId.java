package omi.flyweights.nyse.amexoptions.complexfeed.xdp.v1_3_a.enums;

/**
 * Identifies originating market
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MarketId {

    /**
     * NYSE Cash
     */
    NYSE_CASH(1),

    /**
     * Europe Cash
     */
    EUROPE_CASH(2),

    /**
     * NYSE Arca Cash
     */
    NYSE_ARCA_CASH(3),

    /**
     * NYSE/Arca Options
     */
    NYSE_ARCA_OPTIONS(4),

    /**
     * NYSE/Arca Bonds
     */
    NYSE_ARCA_BONDS(5),

    /**
     * ArcaEdge
     */
    ARCA_EDGE(6),

    /**
     * LIFFE
     */
    LIFFE(7),

    /**
     * NYSE American Options
     */
    NYSE_AMERICAN_OPTIONS(8),

    /**
     * NYSE MKT Cash
     */
    NYSE_MKT_CASH(9);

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
