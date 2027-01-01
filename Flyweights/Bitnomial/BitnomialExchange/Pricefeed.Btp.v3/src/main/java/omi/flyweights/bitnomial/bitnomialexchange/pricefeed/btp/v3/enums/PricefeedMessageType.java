package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v3.enums;

/**
 * Pricefeed message type, the character every Pricefeed message opens with
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PricefeedMessageType {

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
