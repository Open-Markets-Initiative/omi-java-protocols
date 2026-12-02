package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v24_4.enums;

/**
 * Order Book Type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderBookType {

    /**
     * Si Quote Book
     */
    SI_QUOTE_BOOK((short) 1),

    /**
     * Off Book
     */
    OFF_BOOK((short) 2);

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
