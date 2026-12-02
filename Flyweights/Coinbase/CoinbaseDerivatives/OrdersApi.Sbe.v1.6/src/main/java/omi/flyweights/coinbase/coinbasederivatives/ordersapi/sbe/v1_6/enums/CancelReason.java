package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.enums;

/**
 * cancelReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelReason {

    /**
     * EXPIRED
     */
    EXPIRED((short) 0),

    /**
     * CANCELED_BY_USER
     */
    CANCELED_BY_USER((short) 1),

    /**
     * SELF_MATCH_PREVENTION
     */
    SELF_MATCH_PREVENTION((short) 2),

    /**
     * CLIENT_DISCONNECT
     */
    CLIENT_DISCONNECT((short) 3),

    /**
     * PRICE_LIMIT
     */
    PRICE_LIMIT((short) 4),

    /**
     * ADMIN_CANCEL
     */
    ADMIN_CANCEL((short) 5),

    /**
     * MASS_CANCEL
     */
    MASS_CANCEL((short) 6),

    /**
     * STREAM_REPLACED
     */
    STREAM_REPLACED((short) 7),

    /**
     * ACTIVE_LIMIT_EXCEEDED
     */
    ACTIVE_LIMIT_EXCEEDED((short) 8);

    private static final CancelReason[] BY_WIRE = new CancelReason[256];

    static {
        for (CancelReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CancelReason(short wire) {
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
    public static CancelReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
