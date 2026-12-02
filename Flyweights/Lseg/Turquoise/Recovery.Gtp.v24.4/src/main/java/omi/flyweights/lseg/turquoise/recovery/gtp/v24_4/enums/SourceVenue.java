package omi.flyweights.lseg.turquoise.recovery.gtp.v24_4.enums;

/**
 * Mandatory field if Request Level = 1. Not considered for other Request Levels.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SourceVenue {

    /**
     * Turquoise Lit Order Book
     */
    TURQUOISE_LIT_ORDER_BOOK_TGHL(5),

    /**
     * Turquoise Plato Order Book
     */
    TURQUOISE_PLATO_ORDER_BOOK_TGHL(6),

    /**
     * Turquoise Plato Lit Auctions Order Book
     */
    TURQUOISE_PLATO_LIT_AUCTIONS_ORDER_BOOK_TGHL(12),

    /**
     * Turquoise Lit Order Book
     */
    TURQUOISE_LIT_ORDER_BOOK_TGHE(14),

    /**
     * Turquoise Plato Order Book
     */
    TURQUOISE_PLATO_ORDER_BOOK_TGHE(15),

    /**
     * Turquoise Plato Lit Auctions Order Book
     */
    TURQUOISE_PLATO_LIT_AUCTIONS_ORDER_BOOK_TGHE(16);

    private static final SourceVenue[] VALUES = values();

    private final int wire;

    SourceVenue(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SourceVenue get(int wire) {
        for (SourceVenue value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
