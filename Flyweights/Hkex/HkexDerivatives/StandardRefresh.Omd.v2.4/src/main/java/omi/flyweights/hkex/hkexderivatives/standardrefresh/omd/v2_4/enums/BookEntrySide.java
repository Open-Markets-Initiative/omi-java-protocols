package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.enums;

/**
 * Side of the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BookEntrySide {

    /**
     * Bid
     */
    BID((short) 0),

    /**
     * Ask
     */
    ASK((short) 1),

    /**
     * Bid &amp; Ask (for UpdateAction = 74)
     */
    BID_ASK((short) 2);

    private static final BookEntrySide[] BY_WIRE = new BookEntrySide[256];

    static {
        for (BookEntrySide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BookEntrySide(short wire) {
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
    public static BookEntrySide get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
