package omi.six.sixswissexchange.totalview.itch.v1_24_0.enums;

import java.util.Optional;

/**
 * Book Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BookType {

    /**
     * Swiss EBBO
     */
    SWISS_EBBO('E', "Swiss EBBO"),

    /**
     * Quote Driven Market
     */
    QUOTE_DRIVEN_MARKET('L', "Quote Driven Market"),

    /**
     * SwissAtMid
     */
    SWISS_AT_MID('M', "SwissAtMid"),

    /**
     * Central Limit Order Book non-displayed
     */
    CENTRAL_LIMIT_ORDER_BOOK_NON_DISPLAYED('N', "Central Limit Order Book non-displayed"),

    /**
     * Quote on Demand
     */
    QUOTE_ON_DEMAND('Q', "Quote on Demand");

    private final char wire;

    private final String description;

    BookType(char wire, String description) {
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
    public static Optional<BookType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(SWISS_EBBO);
            case 'L' -> Optional.of(QUOTE_DRIVEN_MARKET);
            case 'M' -> Optional.of(SWISS_AT_MID);
            case 'N' -> Optional.of(CENTRAL_LIMIT_ORDER_BOOK_NON_DISPLAYED);
            case 'Q' -> Optional.of(QUOTE_ON_DEMAND);
            default -> Optional.empty();
        };
    }
}
