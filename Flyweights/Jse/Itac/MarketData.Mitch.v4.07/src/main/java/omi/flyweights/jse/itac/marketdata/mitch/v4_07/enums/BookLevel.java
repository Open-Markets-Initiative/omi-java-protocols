package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Whether the book being cleared is order by order or top of book.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BookLevel {

    /**
     * Market By Order
     */
    MARKET_BY_ORDER('0'),

    /**
     * Top Of Book
     */
    TOP_OF_BOOK('1');

    private static final BookLevel[] BY_WIRE = new BookLevel[256];

    static {
        for (BookLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BookLevel(char wire) {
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
    public static BookLevel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
