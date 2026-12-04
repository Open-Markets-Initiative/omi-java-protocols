package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

/**
 * See Snapshot Type Catalog
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SnapshotType {

    /**
     * Full Depth
     */
    FULL_DEPTH((byte) 1),

    /**
     * Price Levels
     */
    PRICE_LEVELS((byte) 2),

    /**
     * Best Offers
     */
    BEST_OFFERS((byte) 3),

    /**
     * Trades
     */
    TRADES((byte) 4),

    /**
     * Full Depth Tradability And Trades
     */
    FULL_DEPTH_TRADABILITY_AND_TRADES((byte) 5),

    /**
     * Price Levels Tradability And Trades
     */
    PRICE_LEVELS_TRADABILITY_AND_TRADES((byte) 6),

    /**
     * Best Offers And Trades
     */
    BEST_OFFERS_AND_TRADES((byte) 7),

    /**
     * Full Depth Tradability And Price Setter Trade
     */
    FULL_DEPTH_TRADABILITY_AND_PRICE_SETTER_TRADE((byte) 8),

    /**
     * Price Levels Tradability And Price Setter Trade
     */
    PRICE_LEVELS_TRADABILITY_AND_PRICE_SETTER_TRADE((byte) 9),

    /**
     * Best Offers And Price Setter Trade
     */
    BEST_OFFERS_AND_PRICE_SETTER_TRADE((byte) 10),

    /**
     * General Indices
     */
    GENERAL_INDICES((byte) 11),

    /**
     * Price Levels Best Offers And Tradability
     */
    PRICE_LEVELS_BEST_OFFERS_AND_TRADABILITY((byte) 12),

    /**
     * Instruments Catalog Consolidated Feed
     */
    INSTRUMENTS_CATALOG_CONSOLIDATED_FEED((byte) 13),

    /**
     * Trades Consolidated Feed
     */
    TRADES_CONSOLIDATED_FEED((byte) 14),

    /**
     * Best Offers Consolidated Feed
     */
    BEST_OFFERS_CONSOLIDATED_FEED((byte) 15),

    /**
     * Full Depth Consolidated Feed
     */
    FULL_DEPTH_CONSOLIDATED_FEED((byte) 16),

    /**
     * Best Offers And Trades Consolidated Feed
     */
    BEST_OFFERS_AND_TRADES_CONSOLIDATED_FEED((byte) 17),

    /**
     * Full Depth And Trades Consolidated Feed
     */
    FULL_DEPTH_AND_TRADES_CONSOLIDATED_FEED((byte) 18),

    /**
     * Agile Snapshot
     */
    AGILE_SNAPSHOT((byte) 19),

    /**
     * Latest Trades
     */
    LATEST_TRADES((byte) 20);

    private static final SnapshotType[] BY_WIRE = new SnapshotType[256];

    static {
        for (SnapshotType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SnapshotType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SnapshotType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
