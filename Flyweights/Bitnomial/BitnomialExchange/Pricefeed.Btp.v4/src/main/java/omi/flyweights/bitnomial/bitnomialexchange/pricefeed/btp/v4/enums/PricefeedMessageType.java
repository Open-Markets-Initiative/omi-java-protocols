package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums;

/**
 * Pricefeed message type, the character every Pricefeed message opens with
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PricefeedMessageType {

    /**
     * Subscribe (BTP version 4 onward): adds the products to the session's subscription set; the first Subscribe narrows the session from the all-products default to exactly the requested set. Each product newly added is answered with its current market state and a fresh book snapshot
     */
    SUBSCRIBE('S'),

    /**
     * Unsubscribe (BTP version 4 onward): removes the products from the session's subscription set; never sends a snapshot
     */
    UNSUBSCRIBE('U'),

    /**
     * Subscribe All (BTP version 4 onward): returns the session to the all-products state
     */
    SUBSCRIBE_ALL('A'),

    /**
     * List Products request (BTP version 4 onward): asks for the products currently available for subscription, answered with one Product Listing per product and a Product Listing End
     */
    LIST_PRODUCTS_REQUEST('Q'),

    /**
     * Product Listing (BTP version 4 onward): one per available product in reply to a List Products request
     */
    PRODUCT_LISTING('P'),

    /**
     * Product Listing End (BTP version 4 onward): terminates the reply to a List Products request
     */
    PRODUCT_LISTING_END('E'),

    /**
     * Trade. Customers are not expected to mutate the book upon a trade: each is accompanied by the level updates that do, and trade updates from a match event are sent before them
     */
    TRADE('T'),

    /**
     * Level update: the current quantity at the respective price level, a cleared level a zero quantity
     */
    LEVEL('L'),

    /**
     * Book snapshot: only the top 10 levels on each side are generated, and Level updates are not sent for a level out of that scope
     */
    BOOK('B'),

    /**
     * Block Trade: very similar to a Trade except that it does not have takerSide and does not interact with the book
     */
    BLOCK_TRADE('X');

    private static final PricefeedMessageType[] BY_WIRE = new PricefeedMessageType[256];

    static {
        for (PricefeedMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PricefeedMessageType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PricefeedMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
