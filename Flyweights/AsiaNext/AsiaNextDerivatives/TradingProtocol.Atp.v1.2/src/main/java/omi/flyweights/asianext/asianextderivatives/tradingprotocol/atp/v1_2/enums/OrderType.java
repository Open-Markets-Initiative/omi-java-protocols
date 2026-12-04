package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums;

/**
 * Order type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderType {

    /**
     * Limit Order
     */
    LIMIT_ORDER((short) 1),

    /**
     * Post-Only Cancel Replace (POCR)
     */
    POST_ONLY_CANCEL_REPLACE((short) 8),

    /**
     * Post-Only (PO)
     */
    POST_ONLY((short) 9),

    /**
     * Order Add Extended only
     */
    RFQ_LIMIT((short) 15),

    /**
     * Order Add Extended only
     */
    RFQ_QUOTE((short) 16);

    private static final OrderType[] BY_WIRE = new OrderType[256];

    static {
        for (OrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderType(short wire) {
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
    public static OrderType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
