package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Order book to be cleared.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SubBook {

    /**
     * Regular
     */
    REGULAR((short) 1),

    /**
     * Off Book
     */
    OFF_BOOK((short) 2),

    /**
     * Bulletin Board
     */
    BULLETIN_BOARD((short) 9),

    /**
     * Negotiated Trades
     */
    NEGOTIATED_TRADES((short) 11),

    /**
     * Fx Auction
     */
    FX_AUCTION((short) 51);

    private static final SubBook[] BY_WIRE = new SubBook[256];

    static {
        for (SubBook value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SubBook(short wire) {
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
    public static SubBook get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
