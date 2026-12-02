package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Identify the type of customer sending the order
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LeiOrderOrigin {

    /**
     * Direct Access Client
     */
    DIRECT_ACCESS_CLIENT((short) 5),

    /**
     * Foreign Dealer Equivalent
     */
    FOREIGN_DEALER_EQUIVALENT((short) 6),

    /**
     * Order Execution Only Service
     */
    ORDER_EXECUTION_ONLY_SERVICE((short) 7);

    private static final LeiOrderOrigin[] BY_WIRE = new LeiOrderOrigin[256];

    static {
        for (LeiOrderOrigin value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LeiOrderOrigin(short wire) {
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
    public static LeiOrderOrigin get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
