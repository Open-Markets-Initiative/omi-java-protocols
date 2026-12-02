package omi.flyweights.nyse.nationalequities.bbo.pillar.v2_5_d.enums;

/**
 * ID of the Originating Market.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MarketId {

    /**
     * Nyse Equities
     */
    NYSE_EQUITIES(1),

    /**
     * Nyse Arca Equities
     */
    NYSE_ARCA_EQUITIES(3),

    /**
     * Nyse Arca Options
     */
    NYSE_ARCA_OPTIONS(4),

    /**
     * Nyse Bonds
     */
    NYSE_BONDS(5),

    /**
     * Nyse American Options
     */
    NYSE_AMERICAN_OPTIONS(8),

    /**
     * Nyse American Equities
     */
    NYSE_AMERICAN_EQUITIES(9),

    /**
     * Nyse National Equities
     */
    NYSE_NATIONAL_EQUITIES(10),

    /**
     * Nyse Texas Equities
     */
    NYSE_TEXAS_EQUITIES(11);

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
