package omi.flyweights.nyse.nyseconsolidated.bqt.xdp.v2_4_b.enums;

/**
 * The ID of the Originating Market.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MarketId {

    /**
     * NYSE Equities
     */
    NYSE_EQUITIES(1),

    /**
     * NYSE Arca Equities
     */
    NYSE_ARCA_EQUITIES(3),

    /**
     * NYSE Arca Options
     */
    NYSE_ARCA_OPTIONS(4),

    /**
     * NYSE Bonds
     */
    NYSE_BONDS(5),

    /**
     * NYSE American Options
     */
    NYSE_AMERICAN_OPTIONS(8),

    /**
     * NYSE American Equities
     */
    NYSE_AMERICAN_EQUITIES(9),

    /**
     * NYSE National Equities
     */
    NYSE_NATIONAL_EQUITIES(10),

    /**
     * NYSE Texas Equities
     */
    NYSE_TEXAS_EQUITIES(11),

    /**
     * Nyse Group Bqt
     */
    NYSE_GROUP_BQT(0),

    /**
     * Nyse Trf
     */
    NYSE_TRF(255);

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
