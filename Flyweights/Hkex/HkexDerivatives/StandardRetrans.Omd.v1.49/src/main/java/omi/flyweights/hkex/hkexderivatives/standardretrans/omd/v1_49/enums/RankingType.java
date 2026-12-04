package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v1_49.enums;

/**
 * This identifies how the instrument is ranked
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RankingType {

    /**
     * Price Then Time
     */
    PRICE_THEN_TIME(1),

    /**
     * Inverted Price Then Time
     */
    INVERTED_PRICE_THEN_TIME(2),

    /**
     * Price, Traders before MM, Time
     */
    PRICE_THEN_TRADERS_THEN_TIME(3),

    /**
     * Inverted Price, Traders before MM, Time
     */
    INVERTED_PRICE_THEN_TRADERS_THEN_TIME(4),

    /**
     * Price, MM before Traders, Time
     */
    PRICE_THEN_MARKET_MAKERS_THEN_TIME(5),

    /**
     * Inverted Price, MM before Traders, Time
     */
    INVERTED_PRICE_THEN_MARKET_MAKERS_THEN_TIME(6),

    /**
     * Price, Baits before Normal Orders, Time
     */
    PRICE_THEN_BAITS_THEN_TIME(7),

    /**
     * Inverted Price, Baits before Normal Orders, Time
     */
    INVERTED_PRICE_THEN_BAITS_THEN_TIME(8),

    /**
     * Price, Own Orders, Time
     */
    PRICE_THEN_OWN_ORDERS_THEN_TIME(11),

    /**
     * Inverted Price, Own Orders, Time
     */
    INVERTED_PRICE_THEN_OWN_ORDERS_THEN_TIME(12);

    private static final RankingType[] VALUES = values();

    private final int wire;

    RankingType(int wire) {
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
    public static RankingType get(int wire) {
        for (RankingType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
