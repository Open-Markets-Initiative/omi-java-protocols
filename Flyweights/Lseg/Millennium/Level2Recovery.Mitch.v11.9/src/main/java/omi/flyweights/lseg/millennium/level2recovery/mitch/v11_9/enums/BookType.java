package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums;

/**
 * Book Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookType {

    /**
     * On Book
     */
    ON_BOOK((short) 1),

    /**
     * Off Book
     */
    OFF_BOOK((short) 2),

    /**
     * Private Rfq
     */
    PRIVATE_RFQ((short) 3);

    private static final BookType[] BY_WIRE = new BookType[256];

    static {
        for (BookType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BookType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BookType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
