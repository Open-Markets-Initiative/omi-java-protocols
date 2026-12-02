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
     * NYSE Cash
     */
    NYSE_CASH(1),

    /**
     * NYSE Arca Cash
     */
    NYSE_ARCA_CASH(3),

    /**
     * NYSE Arca Options
     */
    NYSE_ARCA_OPTIONS(4),

    /**
     * NYSE Bonds
     */
    NYSE_BONDS(5),

    /**
     * Global OTC
     */
    GLOBAL_OTC(6),

    /**
     * NYSE Amex Options
     */
    NYSE_AMEX_OPTIONS(8),

    /**
     * NYSE American Equities
     */
    NYSE_AMERICAN_EQUITIES(9),

    /**
     * NYSE National Equities
     */
    NYSE_NATIONAL_EQUITIES(10);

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
