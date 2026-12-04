package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * The reason for this RFE
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RequestForExecutionReason {

    /**
     * Passive Quote
     */
    PASSIVE_QUOTE((short) 1),

    /**
     * Aggressive Quote
     */
    AGGRESSIVE_QUOTE((short) 2);

    private static final RequestForExecutionReason[] BY_WIRE = new RequestForExecutionReason[256];

    static {
        for (RequestForExecutionReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RequestForExecutionReason(short wire) {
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
    public static RequestForExecutionReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
