package omi.hkex.hkexderivatives.standardretrans.omd.v1_49.enums;

import java.util.Optional;

/**
 * This identifies how the instrument is ranked
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RankingType {

    /**
     * Price Then Time
     */
    PRICE_THEN_TIME(1, "Price Then Time"),

    /**
     * Inverted Price Then Time
     */
    INVERTED_PRICE_THEN_TIME(2, "Inverted Price Then Time"),

    /**
     * Price, Traders before MM, Time
     */
    PRICE_THEN_TRADERS_THEN_TIME(3, "Price, Traders before MM, Time"),

    /**
     * Inverted Price, Traders before MM, Time
     */
    INVERTED_PRICE_THEN_TRADERS_THEN_TIME(4, "Inverted Price, Traders before MM, Time"),

    /**
     * Price, MM before Traders, Time
     */
    PRICE_THEN_MARKET_MAKERS_THEN_TIME(5, "Price, MM before Traders, Time"),

    /**
     * Inverted Price, MM before Traders, Time
     */
    INVERTED_PRICE_THEN_MARKET_MAKERS_THEN_TIME(6, "Inverted Price, MM before Traders, Time"),

    /**
     * Price, Baits before Normal Orders, Time
     */
    PRICE_THEN_BAITS_THEN_TIME(7, "Price, Baits before Normal Orders, Time"),

    /**
     * Inverted Price, Baits before Normal Orders, Time
     */
    INVERTED_PRICE_THEN_BAITS_THEN_TIME(8, "Inverted Price, Baits before Normal Orders, Time"),

    /**
     * Price, Own Orders, Time
     */
    PRICE_THEN_OWN_ORDERS_THEN_TIME(11, "Price, Own Orders, Time"),

    /**
     * Inverted Price, Own Orders, Time
     */
    INVERTED_PRICE_THEN_OWN_ORDERS_THEN_TIME(12, "Inverted Price, Own Orders, Time");

    private final int wire;

    private final String description;

    RankingType(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<RankingType> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(PRICE_THEN_TIME);
            case 2 -> Optional.of(INVERTED_PRICE_THEN_TIME);
            case 3 -> Optional.of(PRICE_THEN_TRADERS_THEN_TIME);
            case 4 -> Optional.of(INVERTED_PRICE_THEN_TRADERS_THEN_TIME);
            case 5 -> Optional.of(PRICE_THEN_MARKET_MAKERS_THEN_TIME);
            case 6 -> Optional.of(INVERTED_PRICE_THEN_MARKET_MAKERS_THEN_TIME);
            case 7 -> Optional.of(PRICE_THEN_BAITS_THEN_TIME);
            case 8 -> Optional.of(INVERTED_PRICE_THEN_BAITS_THEN_TIME);
            case 11 -> Optional.of(PRICE_THEN_OWN_ORDERS_THEN_TIME);
            case 12 -> Optional.of(INVERTED_PRICE_THEN_OWN_ORDERS_THEN_TIME);
            default -> Optional.empty();
        };
    }
}
