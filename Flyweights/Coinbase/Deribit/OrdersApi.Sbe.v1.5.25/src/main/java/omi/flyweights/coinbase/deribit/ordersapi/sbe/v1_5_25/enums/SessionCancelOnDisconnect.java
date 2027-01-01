package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * sessionCancelOnDisconnect
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SessionCancelOnDisconnect {

    /**
     * FALSE
     */
    FALSE((byte) 0),

    /**
     * TRUE
     */
    TRUE((byte) 1);

    private static final SessionCancelOnDisconnect[] BY_WIRE = new SessionCancelOnDisconnect[256];

    static {
        for (SessionCancelOnDisconnect value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SessionCancelOnDisconnect(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SessionCancelOnDisconnect get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
