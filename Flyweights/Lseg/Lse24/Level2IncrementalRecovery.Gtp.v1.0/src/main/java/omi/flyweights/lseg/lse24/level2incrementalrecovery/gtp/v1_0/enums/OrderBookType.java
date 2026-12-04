package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums;

/**
 * Order book the status applies to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderBookType {

    /**
     * Indicative Non Executable Quote Book
     */
    INDICATIVE_NON_EXECUTABLE_QUOTE_BOOK((short) 1),

    /**
     * Off Book
     */
    OFF_BOOK((short) 2),

    /**
     * Electronic Order Book
     */
    ELECTRONIC_ORDER_BOOK((short) 3),

    /**
     * Private Rfq
     */
    PRIVATE_RFQ((short) 4);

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
