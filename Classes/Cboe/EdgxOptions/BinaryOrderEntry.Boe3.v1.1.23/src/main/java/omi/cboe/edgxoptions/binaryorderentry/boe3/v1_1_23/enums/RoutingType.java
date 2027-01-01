package omi.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

import java.util.Optional;

/**
 * 1st character
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingType {

    /**
     * Book Only (will remove from local book)
     */
    BOOK_ONLY('B', "Book Only (will remove from local book)"),

    /**
     * Post Only
     */
    POST_ONLY('P', "Post Only"),

    /**
     * Routable
     */
    ROUTABLE('R', "Routable"),

    /**
     * Super Aggressive - Cross or Lock (order will be removed from the book and routed to any quote that is locking or crossing the order)
     */
    SUPER_AGGRESSIVE('S', "Super Aggressive - Cross or Lock (order will be removed from the book and routed to any quote that is locking or crossing the order)"),

    /**
     * Aggressive - Cross Only (order will be removed from the book and routed to any quote that is crossing the order)
     */
    AGGRESSIVE('X', "Aggressive - Cross Only (order will be removed from the book and routed to any quote that is crossing the order)"),

    /**
     * Complex Book Only, allowed to interact with other complex orders only
     */
    COMPLEX_BOOK_ONLY('D', "Complex Book Only, allowed to interact with other complex orders only");

    private final char wire;

    private final String description;

    RoutingType(char wire, String description) {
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
    public static Optional<RoutingType> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BOOK_ONLY);
            case 'P' -> Optional.of(POST_ONLY);
            case 'R' -> Optional.of(ROUTABLE);
            case 'S' -> Optional.of(SUPER_AGGRESSIVE);
            case 'X' -> Optional.of(AGGRESSIVE);
            case 'D' -> Optional.of(COMPLEX_BOOK_ONLY);
            default -> Optional.empty();
        };
    }
}
