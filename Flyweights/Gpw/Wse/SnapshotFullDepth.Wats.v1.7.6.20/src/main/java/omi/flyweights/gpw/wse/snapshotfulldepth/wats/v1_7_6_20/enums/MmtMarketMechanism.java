package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Market Mechanism
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtMarketMechanism {

    /**
     * 1 = Central Limit Order Book
     */
    CENTRAL_LIMIT_ORDER_BOOK((short) 1),

    /**
     * 2 = Quote Driven Market
     */
    QUOTE_DRIVEN_MARKET((short) 2),

    /**
     * 3 = Dark Order Book
     */
    DARK_ORDER_BOOK((short) 3),

    /**
     * 4 = Off Book
     */
    OFF_BOOK((short) 4),

    /**
     * 5 = Periodic Auction
     */
    PERIODIC_AUCTION((short) 5),

    /**
     * 6 = Request For Quotes
     */
    REQUEST_FOR_QUOTES((short) 6),

    /**
     * 7 = Any other including Hybrid
     */
    OTHER((short) 7);

    private static final MmtMarketMechanism[] BY_WIRE = new MmtMarketMechanism[256];

    static {
        for (MmtMarketMechanism value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtMarketMechanism(short wire) {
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
    public static MmtMarketMechanism get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
