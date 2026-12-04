package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums;

/**
 * Breach handling action applied.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BreachActionResponse {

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
     * Block
     */
    BLOCK((short) 3);

    private static final BreachActionResponse[] BY_WIRE = new BreachActionResponse[256];

    static {
        for (BreachActionResponse value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BreachActionResponse(short wire) {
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
    public static BreachActionResponse get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
