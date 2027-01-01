package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Type of market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Normal
     */
    NORMAL((short) 1, "Normal"),

    /**
     * Odd lot
     */
    ODD_LOT((short) 2, "Odd lot"),

    /**
     * Spot
     */
    SPOT((short) 3, "Spot"),

    /**
     * Auction
     */
    AUCTION((short) 4, "Auction");

    private final short wire;

    private final String description;

    MarketType(short wire, String description) {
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
    public static Optional<MarketType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NORMAL);
            case 2 -> Optional.of(ODD_LOT);
            case 3 -> Optional.of(SPOT);
            case 4 -> Optional.of(AUCTION);
            default -> Optional.empty();
        };
    }
}
