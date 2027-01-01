package omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

import java.util.Optional;

/**
 * See Market State Code
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketState {

    /**
     * Open: new orders and cancels can be submitted, matches are possible
     */
    OPEN('O', "Open: new orders and cancels can be submitted, matches are possible"),

    /**
     * Halt: the market is paused, the book is persisted, cancels are allowed but new orders and matches are not
     */
    HALT('H', "Halt: the market is paused, the book is persisted, cancels are allowed but new orders and matches are not"),

    /**
     * Close: the market has been closed, no new orders are allowed, and the book has been cleared
     */
    CLOSE('C', "Close: the market has been closed, no new orders are allowed, and the book has been cleared");

    private final char wire;

    private final String description;

    MarketState(char wire, String description) {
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
    public static Optional<MarketState> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPEN);
            case 'H' -> Optional.of(HALT);
            case 'C' -> Optional.of(CLOSE);
            default -> Optional.empty();
        };
    }
}
