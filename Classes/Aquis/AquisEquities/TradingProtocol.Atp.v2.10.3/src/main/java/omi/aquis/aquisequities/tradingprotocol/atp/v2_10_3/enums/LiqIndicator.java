package omi.aquis.aquisequities.tradingprotocol.atp.v2_10_3.enums;

import java.util.Optional;

/**
 * Liquidity indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiqIndicator {

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY((short) 1, "Added Liquidity"),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY((short) 2, "Removed Liquidity"),

    /**
     * Removed liquidity (hidden quantity)
     */
    REMOVED_LIQUIDITY_HIDDEN_QUANTITY((short) 3, "Removed liquidity (hidden quantity)"),

    /**
     * Auction (MaC)
     */
    AUCTION_MAC((short) 4, "Auction (MaC)"),

    /**
     * Auction on Demand (AoD)
     */
    AUCTION_ON_DEMAND((short) 6, "Auction on Demand (AoD)");

    private final short wire;

    private final String description;

    LiqIndicator(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<LiqIndicator> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(ADDED_LIQUIDITY);
            case 2 -> Optional.of(REMOVED_LIQUIDITY);
            case 3 -> Optional.of(REMOVED_LIQUIDITY_HIDDEN_QUANTITY);
            case 4 -> Optional.of(AUCTION_MAC);
            case 6 -> Optional.of(AUCTION_ON_DEMAND);
            default -> Optional.empty();
        };
    }
}
