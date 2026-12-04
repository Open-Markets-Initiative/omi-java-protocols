package omi.jse.itac.basicnativetradingrecovery.ntgi.v4_05.enums;

import java.util.Optional;

/**
 * Whether the fill was a result of a liquidity provider providing or a liquidity taker taking the liquidity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LiquidityIndicator {

    /**
     * Unset
     */
    UNSET((short) 0, "Unset"),

    /**
     * Added Liquidity
     */
    ADDED_LIQUIDITY((short) 1, "Added Liquidity"),

    /**
     * Removed Liquidity
     */
    REMOVED_LIQUIDITY((short) 2, "Removed Liquidity"),

    /**
     * Auction
     */
    AUCTION((short) 4, "Auction");

    private final short wire;

    private final String description;

    LiquidityIndicator(short wire, String description) {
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
    public static Optional<LiquidityIndicator> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(UNSET);
            case 1 -> Optional.of(ADDED_LIQUIDITY);
            case 2 -> Optional.of(REMOVED_LIQUIDITY);
            case 4 -> Optional.of(AUCTION);
            default -> Optional.empty();
        };
    }
}
