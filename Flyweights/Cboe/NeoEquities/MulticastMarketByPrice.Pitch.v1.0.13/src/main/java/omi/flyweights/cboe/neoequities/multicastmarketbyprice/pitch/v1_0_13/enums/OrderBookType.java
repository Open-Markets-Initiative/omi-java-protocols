package omi.flyweights.cboe.neoequities.multicastmarketbyprice.pitch.v1_0_13.enums;

/**
 * Order book to which the trading status applies.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderBookType {

    /**
     * All Books
     */
    ALL_BOOKS((short) 0),

    /**
     * Neo L
     */
    NEO_L((short) 3),

    /**
     * Neo N
     */
    NEO_N((short) 4),

    /**
     * Neo D
     */
    NEO_D((short) 5),

    /**
     * Crossing Facility
     */
    CROSSING_FACILITY((short) 6),

    /**
     * Sst
     */
    SST((short) 7);

    private static final OrderBookType[] BY_WIRE = new OrderBookType[256];

    static {
        for (OrderBookType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderBookType(short wire) {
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
    public static OrderBookType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
