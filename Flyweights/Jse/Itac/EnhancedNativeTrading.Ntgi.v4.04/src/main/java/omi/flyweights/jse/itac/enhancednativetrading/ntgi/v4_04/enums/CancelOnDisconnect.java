package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums;

/**
 * Whether the order is cancelled on disconnect
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelOnDisconnect {

    /**
     * Do Not Cancel
     */
    DO_NOT_CANCEL((short) 0),

    /**
     * Cancel
     */
    CANCEL((short) 1);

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
