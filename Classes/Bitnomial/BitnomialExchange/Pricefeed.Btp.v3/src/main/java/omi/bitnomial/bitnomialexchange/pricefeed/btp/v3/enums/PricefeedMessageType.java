package omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.enums;

import java.util.Optional;

/**
 * Pricefeed message type, the character every Pricefeed message opens with
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PricefeedMessageType {

    /**
     * Trade. Customers are not expected to mutate the book upon a trade: each is accompanied by the level updates that do, and trade updates from a match event are sent before them
     */
    TRADE('T', "Trade. Customers are not expected to mutate the book upon a trade: each is accompanied by the level updates that do, and trade updates from a match event are sent before them"),

    /**
     * Level update: the current quantity at the respective price level, a cleared level a zero quantity
     */
    LEVEL('L', "Level update: the current quantity at the respective price level, a cleared level a zero quantity"),

    /**
     * Book snapshot: only the top 10 levels on each side are generated, and Level updates are not sent for a level out of that scope
     */
    BOOK('B', "Book snapshot: only the top 10 levels on each side are generated, and Level updates are not sent for a level out of that scope"),

    /**
     * Block Trade: very similar to a Trade except that it does not have takerSide and does not interact with the book
     */
    BLOCK_TRADE('X', "Block Trade: very similar to a Trade except that it does not have takerSide and does not interact with the book");

    private final char wire;

    private final String description;

    PricefeedMessageType(char wire, String description) {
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
    public static Optional<PricefeedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(TRADE);
            case 'L' -> Optional.of(LEVEL);
            case 'B' -> Optional.of(BOOK);
            case 'X' -> Optional.of(BLOCK_TRADE);
            default -> Optional.empty();
        };
    }
}
