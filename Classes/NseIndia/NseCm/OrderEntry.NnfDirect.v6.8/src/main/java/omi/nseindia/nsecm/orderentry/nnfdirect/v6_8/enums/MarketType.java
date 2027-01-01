package omi.nseindia.nsecm.orderentry.nnfdirect.v6_8.enums;

import java.util.Optional;

/**
 * This field should contain the value to denote the type of market, • ‘1’ for Normal Market
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Normal Market
     */
    NORMAL_MARKET((short) 1, "Normal Market"),

    /**
     * Odd Lot Market
     */
    ODD_LOT_MARKET((short) 2, "Odd Lot Market"),

    /**
     * Spot Market
     */
    SPOT_MARKET((short) 3, "Spot Market"),

    /**
     * Auction Market
     */
    AUCTION_MARKET((short) 4, "Auction Market"),

    /**
     * Call auction1 Market
     */
    CALL_AUCTION_1_MARKET((short) 5, "Call auction1 Market"),

    /**
     * Call auction2 Market
     */
    CALL_AUCTION_2_MARKET((short) 6, "Call auction2 Market");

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
            case 1 -> Optional.of(NORMAL_MARKET);
            case 2 -> Optional.of(ODD_LOT_MARKET);
            case 3 -> Optional.of(SPOT_MARKET);
            case 4 -> Optional.of(AUCTION_MARKET);
            case 5 -> Optional.of(CALL_AUCTION_1_MARKET);
            case 6 -> Optional.of(CALL_AUCTION_2_MARKET);
            default -> Optional.empty();
        };
    }
}
