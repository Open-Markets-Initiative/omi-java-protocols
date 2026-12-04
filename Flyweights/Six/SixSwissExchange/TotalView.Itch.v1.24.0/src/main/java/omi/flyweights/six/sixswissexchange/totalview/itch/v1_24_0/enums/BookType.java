package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums;

/**
 * Book Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BookType {

    /**
     * Swiss EBBO
     */
    SWISS_EBBO('E'),

    /**
     * Quote Driven Market
     */
    QUOTE_DRIVEN_MARKET('L'),

    /**
     * SwissAtMid
     */
    SWISS_AT_MID('M'),

    /**
     * Central Limit Order Book non-displayed
     */
    CENTRAL_LIMIT_ORDER_BOOK_NON_DISPLAYED('N'),

    /**
     * Quote on Demand
     */
    QUOTE_ON_DEMAND('Q');

    private static final BookType[] BY_WIRE = new BookType[256];

    static {
        for (BookType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BookType(char wire) {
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
    public static BookType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
