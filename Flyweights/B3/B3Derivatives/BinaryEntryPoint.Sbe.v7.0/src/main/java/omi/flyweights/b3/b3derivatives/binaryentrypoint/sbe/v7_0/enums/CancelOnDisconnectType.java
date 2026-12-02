package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums;

/**
 * cancelOnDisconnectType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelOnDisconnectType {

    /**
     * DO_NOT_CANCEL_ON_DISCONNECT_OR_TERMINATE
     */
    DO_NOT_CANCEL_ON_DISCONNECT_OR_TERMINATE((short) 0),

    /**
     * CANCEL_ON_DISCONNECT_ONLY
     */
    CANCEL_ON_DISCONNECT_ONLY((short) 1),

    /**
     * CANCEL_ON_TERMINATE_ONLY
     */
    CANCEL_ON_TERMINATE_ONLY((short) 2),

    /**
     * CANCEL_ON_DISCONNECT_OR_TERMINATE
     */
    CANCEL_ON_DISCONNECT_OR_TERMINATE((short) 3);

    private static final CancelOnDisconnectType[] BY_WIRE = new CancelOnDisconnectType[256];

    static {
        for (CancelOnDisconnectType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CancelOnDisconnectType(short wire) {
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
    public static CancelOnDisconnectType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
