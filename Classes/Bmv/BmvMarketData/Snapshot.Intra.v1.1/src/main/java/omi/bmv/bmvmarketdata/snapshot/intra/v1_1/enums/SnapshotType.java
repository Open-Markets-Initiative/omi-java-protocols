package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.enums;

import java.util.Optional;

/**
 * See Snapshot Type Catalog
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SnapshotType {

    /**
     * Full Depth
     */
    FULL_DEPTH((byte) 1, "Full Depth"),

    /**
     * Price Levels
     */
    PRICE_LEVELS((byte) 2, "Price Levels"),

    /**
     * Best Offers
     */
    BEST_OFFERS((byte) 3, "Best Offers"),

    /**
     * Trades
     */
    TRADES((byte) 4, "Trades"),

    /**
     * Full Depth Tradability And Trades
     */
    FULL_DEPTH_TRADABILITY_AND_TRADES((byte) 5, "Full Depth Tradability And Trades"),

    /**
     * Price Levels Tradability And Trades
     */
    PRICE_LEVELS_TRADABILITY_AND_TRADES((byte) 6, "Price Levels Tradability And Trades"),

    /**
     * Best Offers And Trades
     */
    BEST_OFFERS_AND_TRADES((byte) 7, "Best Offers And Trades"),

    /**
     * Full Depth Tradability And Price Setter Trade
     */
    FULL_DEPTH_TRADABILITY_AND_PRICE_SETTER_TRADE((byte) 8, "Full Depth Tradability And Price Setter Trade"),

    /**
     * Price Levels Tradability And Price Setter Trade
     */
    PRICE_LEVELS_TRADABILITY_AND_PRICE_SETTER_TRADE((byte) 9, "Price Levels Tradability And Price Setter Trade"),

    /**
     * Best Offers And Price Setter Trade
     */
    BEST_OFFERS_AND_PRICE_SETTER_TRADE((byte) 10, "Best Offers And Price Setter Trade"),

    /**
     * General Indices
     */
    GENERAL_INDICES((byte) 11, "General Indices"),

    /**
     * Price Levels Best Offers And Tradability
     */
    PRICE_LEVELS_BEST_OFFERS_AND_TRADABILITY((byte) 12, "Price Levels Best Offers And Tradability"),

    /**
     * Instruments Catalog Consolidated Feed
     */
    INSTRUMENTS_CATALOG_CONSOLIDATED_FEED((byte) 13, "Instruments Catalog Consolidated Feed"),

    /**
     * Trades Consolidated Feed
     */
    TRADES_CONSOLIDATED_FEED((byte) 14, "Trades Consolidated Feed"),

    /**
     * Best Offers Consolidated Feed
     */
    BEST_OFFERS_CONSOLIDATED_FEED((byte) 15, "Best Offers Consolidated Feed"),

    /**
     * Full Depth Consolidated Feed
     */
    FULL_DEPTH_CONSOLIDATED_FEED((byte) 16, "Full Depth Consolidated Feed"),

    /**
     * Best Offers And Trades Consolidated Feed
     */
    BEST_OFFERS_AND_TRADES_CONSOLIDATED_FEED((byte) 17, "Best Offers And Trades Consolidated Feed"),

    /**
     * Full Depth And Trades Consolidated Feed
     */
    FULL_DEPTH_AND_TRADES_CONSOLIDATED_FEED((byte) 18, "Full Depth And Trades Consolidated Feed"),

    /**
     * Agile Snapshot
     */
    AGILE_SNAPSHOT((byte) 19, "Agile Snapshot"),

    /**
     * Latest Trades
     */
    LATEST_TRADES((byte) 20, "Latest Trades");

    private final byte wire;

    private final String description;

    SnapshotType(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<SnapshotType> fromWire(byte wire) {
        return switch (wire) {
            case 1 -> Optional.of(FULL_DEPTH);
            case 2 -> Optional.of(PRICE_LEVELS);
            case 3 -> Optional.of(BEST_OFFERS);
            case 4 -> Optional.of(TRADES);
            case 5 -> Optional.of(FULL_DEPTH_TRADABILITY_AND_TRADES);
            case 6 -> Optional.of(PRICE_LEVELS_TRADABILITY_AND_TRADES);
            case 7 -> Optional.of(BEST_OFFERS_AND_TRADES);
            case 8 -> Optional.of(FULL_DEPTH_TRADABILITY_AND_PRICE_SETTER_TRADE);
            case 9 -> Optional.of(PRICE_LEVELS_TRADABILITY_AND_PRICE_SETTER_TRADE);
            case 10 -> Optional.of(BEST_OFFERS_AND_PRICE_SETTER_TRADE);
            case 11 -> Optional.of(GENERAL_INDICES);
            case 12 -> Optional.of(PRICE_LEVELS_BEST_OFFERS_AND_TRADABILITY);
            case 13 -> Optional.of(INSTRUMENTS_CATALOG_CONSOLIDATED_FEED);
            case 14 -> Optional.of(TRADES_CONSOLIDATED_FEED);
            case 15 -> Optional.of(BEST_OFFERS_CONSOLIDATED_FEED);
            case 16 -> Optional.of(FULL_DEPTH_CONSOLIDATED_FEED);
            case 17 -> Optional.of(BEST_OFFERS_AND_TRADES_CONSOLIDATED_FEED);
            case 18 -> Optional.of(FULL_DEPTH_AND_TRADES_CONSOLIDATED_FEED);
            case 19 -> Optional.of(AGILE_SNAPSHOT);
            case 20 -> Optional.of(LATEST_TRADES);
            default -> Optional.empty();
        };
    }
}
