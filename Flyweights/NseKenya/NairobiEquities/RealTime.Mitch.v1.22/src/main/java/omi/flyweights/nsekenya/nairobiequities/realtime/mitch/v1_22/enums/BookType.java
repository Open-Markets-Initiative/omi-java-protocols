package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums;

/**
 * Type of book to be cleared.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BookType {

    /**
     * Mbp Mbo Statistics
     */
    MBP_MBO_STATISTICS('0'),

    /**
     * Top Of Book
     */
    TOP_OF_BOOK('1');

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
