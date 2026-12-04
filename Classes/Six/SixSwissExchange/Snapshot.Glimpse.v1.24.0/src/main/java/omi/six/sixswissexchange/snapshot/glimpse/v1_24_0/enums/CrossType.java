package omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

import java.util.Optional;

/**
 * Cross type code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Closing Auction
     */
    CLOSING_AUCTION('C', "Closing Auction"),

    /**
     * Intraday Auction
     */
    INTRADAY_AUCTION('I', "Intraday Auction"),

    /**
     * Pre-Opening Auction
     */
    PRE_OPENING_AUCTION('O', "Pre-Opening Auction");

    private final char wire;

    private final String description;

    CrossType(char wire, String description) {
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
    public static Optional<CrossType> fromWire(char wire) {
        return switch (wire) {
            case 'C' -> Optional.of(CLOSING_AUCTION);
            case 'I' -> Optional.of(INTRADAY_AUCTION);
            case 'O' -> Optional.of(PRE_OPENING_AUCTION);
            default -> Optional.empty();
        };
    }
}
