package omi.athex.athexderivatives.relaxed.ids.v5_2.enums;

import java.util.Optional;

/**
 * Which side of the market the quote is
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteType {

    /**
     * Bid
     */
    BID('1', "Bid"),

    /**
     * Offer
     */
    OFFER('2', "Offer");

    private final char wire;

    private final String description;

    QuoteType(char wire, String description) {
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
    public static Optional<QuoteType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(BID);
            case '2' -> Optional.of(OFFER);
            default -> Optional.empty();
        };
    }
}
