package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Order book the status relates to.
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
     * Odd Lot
     */
    ODD_LOT((short) 3),

    /**
     * Block Trade
     */
    BLOCK_TRADE((short) 4),

    /**
     * All Or None
     */
    ALL_OR_NONE((short) 5),

    /**
     * Early Settlement
     */
    EARLY_SETTLEMENT((short) 6),

    /**
     * Auction
     */
    AUCTION((short) 7),

    /**
     * Bulletin Board
     */
    BULLETIN_BOARD((short) 9);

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
