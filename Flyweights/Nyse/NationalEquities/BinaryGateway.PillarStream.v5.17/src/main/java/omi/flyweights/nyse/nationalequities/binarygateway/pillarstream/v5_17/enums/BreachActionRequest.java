package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Breach Action Request enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BreachActionRequest {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Notifications Only
     */
    NOTIFICATIONS_ONLY((short) 1),

    /**
     * Cancel Non-Auction Orders and Block
     */
    CANCEL_NON_AUCTION_ORDERS_AND_BLOCK((short) 2),

    /**
     * Block Only
     */
    BLOCK_ONLY((short) 3);

    private static final BreachActionRequest[] BY_WIRE = new BreachActionRequest[256];

    static {
        for (BreachActionRequest value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BreachActionRequest(short wire) {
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
    public static BreachActionRequest get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
