package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums;

/**
 * Sub Book
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SubBook {

    /**
     * Regular Trades
     */
    REGULAR_TRADES((short) 0),

    /**
     * Rfq Trades
     */
    RFQ_TRADES((short) 11);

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
