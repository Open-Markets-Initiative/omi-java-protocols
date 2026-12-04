package omi.jse.itac.marketdata.mitch.v4_07.enums;

import java.util.Optional;

/**
 * Whether the book being cleared is order by order or top of book.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BookLevel {

    /**
     * Market By Order
     */
    MARKET_BY_ORDER('0', "Market By Order"),

    /**
     * Top Of Book
     */
    TOP_OF_BOOK('1', "Top Of Book");

    private final char wire;

    private final String description;

    BookLevel(char wire, String description) {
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
    public static Optional<BookLevel> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(MARKET_BY_ORDER);
            case '1' -> Optional.of(TOP_OF_BOOK);
            default -> Optional.empty();
        };
    }
}
