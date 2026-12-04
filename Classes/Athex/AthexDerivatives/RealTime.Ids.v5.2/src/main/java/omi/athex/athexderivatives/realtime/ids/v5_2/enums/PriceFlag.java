package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * Which of the three prices the message carries
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFlag {

    /**
     * Projected Auction price
     */
    PROJECTED_AUCTION_PRICE('0', "Projected Auction price"),

    /**
     * Auction Open Price
     */
    AUCTION_OPEN_PRICE('1', "Auction Open Price"),

    /**
     * Projected Close
     */
    PROJECTED_CLOSE('2', "Projected Close");

    private final char wire;

    private final String description;

    PriceFlag(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<PriceFlag> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(PROJECTED_AUCTION_PRICE);
            case '1' -> Optional.of(AUCTION_OPEN_PRICE);
            case '2' -> Optional.of(PROJECTED_CLOSE);
            default -> Optional.empty();
        };
    }
}
