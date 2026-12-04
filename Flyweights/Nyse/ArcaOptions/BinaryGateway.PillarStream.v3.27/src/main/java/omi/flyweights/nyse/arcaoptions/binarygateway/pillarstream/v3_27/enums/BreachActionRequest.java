package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Action to take when a risk limit breach occurs
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BreachActionRequest {

    /**
     * No breach action
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Send notifications only
     */
    NOTIFICATIONS_ONLY((short) 1),

    /**
     * Cancel non-auction orders and block further activity
     */
    CANCEL_AND_BLOCK((short) 2),

    /**
     * Block further activity only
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
