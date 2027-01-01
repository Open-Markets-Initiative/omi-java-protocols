package omi.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

import java.util.Optional;

/**
 * Market the contract trades in
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketType {

    /**
     * Normal Market
     */
    NORMAL_MARKET((short) 1, "Normal Market"),

    /**
     * Not used
     */
    ODD_LOT_MARKET((short) 2, "Not used"),

    /**
     * Not used
     */
    SPOT_MARKET((short) 3, "Not used"),

    /**
     * Not used
     */
    AUCTION_MARKET((short) 4, "Not used");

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
            default -> Optional.empty();
        };
    }
}
