package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums;

/**
 * Type of snapshot being requested.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SnapshotType {

    /**
     * Order Book
     */
    ORDER_BOOK((short) 0),

    /**
     * Symbol Status
     */
    SYMBOL_STATUS((short) 1),

    /**
     * Instrument
     */
    INSTRUMENT((short) 2),

    /**
     * Trades
     */
    TRADES((short) 3),

    /**
     * Book Level Statistics
     */
    BOOK_LEVEL_STATISTICS((short) 4),

    /**
     * News
     */
    NEWS((short) 5),

    /**
     * Top Of Book
     */
    TOP_OF_BOOK((short) 8);

    private static final SnapshotType[] BY_WIRE = new SnapshotType[256];

    static {
        for (SnapshotType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SnapshotType(short wire) {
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
    public static SnapshotType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
