package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Cancel on disconnect behavior for the session
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelOnDisconnect {

    /**
     * Enable cancel on disconnect for day orders only, with standard exclusions
     */
    CANCEL_DAY_ORDERS((short) 1),

    /**
     * Enable cancel on disconnect for all orders in the session
     */
    CANCEL_ALL_ORDERS((short) 2);

    private static final CancelOnDisconnect[] BY_WIRE = new CancelOnDisconnect[256];

    static {
        for (CancelOnDisconnect value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CancelOnDisconnect(short wire) {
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
    public static CancelOnDisconnect get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
