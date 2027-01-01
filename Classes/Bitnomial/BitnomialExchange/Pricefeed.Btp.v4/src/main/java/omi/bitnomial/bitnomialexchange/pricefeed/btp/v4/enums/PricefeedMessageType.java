package omi.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

import java.util.Optional;

/**
 * Pricefeed message type, the character every Pricefeed message opens with
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PricefeedMessageType {

    /**
     * Subscribe (BTP version 4 onward): adds the products to the session's subscription set; the first Subscribe narrows the session from the all-products default to exactly the requested set. Each product newly added is answered with its current market state and a fresh book snapshot
     */
    SUBSCRIBE('S', "Subscribe (BTP version 4 onward): adds the products to the session's subscription set; the first Subscribe narrows the session from the all-products default to exactly the requested set. Each product newly added is answered with its current market state and a fresh book snapshot"),

    /**
     * Unsubscribe (BTP version 4 onward): removes the products from the session's subscription set; never sends a snapshot
     */
    UNSUBSCRIBE('U', "Unsubscribe (BTP version 4 onward): removes the products from the session's subscription set; never sends a snapshot"),

    /**
     * Subscribe All (BTP version 4 onward): returns the session to the all-products state
     */
    SUBSCRIBE_ALL('A', "Subscribe All (BTP version 4 onward): returns the session to the all-products state"),

    /**
     * List Products request (BTP version 4 onward): asks for the products currently available for subscription, answered with one Product Listing per product and a Product Listing End
     */
    LIST_PRODUCTS_REQUEST('Q', "List Products request (BTP version 4 onward): asks for the products currently available for subscription, answered with one Product Listing per product and a Product Listing End"),

    /**
     * Product Listing (BTP version 4 onward): one per available product in reply to a List Products request
     */
    PRODUCT_LISTING('P', "Product Listing (BTP version 4 onward): one per available product in reply to a List Products request"),

    /**
     * Product Listing End (BTP version 4 onward): terminates the reply to a List Products request
     */
    PRODUCT_LISTING_END('E', "Product Listing End (BTP version 4 onward): terminates the reply to a List Products request"),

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
            case 'S' -> Optional.of(SUBSCRIBE);
            case 'U' -> Optional.of(UNSUBSCRIBE);
            case 'A' -> Optional.of(SUBSCRIBE_ALL);
            case 'Q' -> Optional.of(LIST_PRODUCTS_REQUEST);
            case 'P' -> Optional.of(PRODUCT_LISTING);
            case 'E' -> Optional.of(PRODUCT_LISTING_END);
            case 'T' -> Optional.of(TRADE);
            case 'L' -> Optional.of(LEVEL);
            case 'B' -> Optional.of(BOOK);
            case 'X' -> Optional.of(BLOCK_TRADE);
            default -> Optional.empty();
        };
    }
}
