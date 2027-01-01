package omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.enums;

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
     * Auction Market
     */
    AUCTION_MARKET((short) 4, "Auction Market");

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
            case 4 -> Optional.of(AUCTION_MARKET);
            default -> Optional.empty();
        };
    }
}
