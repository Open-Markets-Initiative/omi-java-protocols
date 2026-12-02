package omi.flyweights.jpx.osederivatives.geniuminet.ouch.v5_0.enums;

/**
 * System-defined reason code for the cancellation.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CancelReason {

    /**
     * Order was canceled by the user.
     */
    CANCELED_BY_USER((short) 1),

    /**
     * Order was inactivated by the system.
     */
    ORDER_INACTIVATED((short) 4),

    /**
     * Order was canceled by the system.
     */
    CANCELED_BY_SYSTEM((short) 9),

    /**
     * Order was canceled by a proxy.
     */
    CANCELED_BY_PROXY((short) 10),

    /**
     * Order was canceled due to a system limit change.
     */
    CANCELED_BY_SYSTEM_LIMIT_CHANGE((short) 15),

    /**
     * Order was deleted after time validity expiration.
     */
    DELETED_BY_TIME_VALIDITY_EXPIRATION((short) 19),

    /**
     * Order was canceled due to ISS.
     */
    CANCELED_DUE_TO_ISS((short) 20),

    /**
     * Order was inactivated due to ISS.
     */
    INACTIVATED_DUE_TO_ISS((short) 21),

    /**
     * Order was canceled after the auction.
     */
    CANCELED_AFTER_AUCTION((short) 34),

    /**
     * Order was canceled by system delta protection.
     */
    CANCELED_BY_SYSTEM_DELTA_PROTECTION((short) 41),

    /**
     * Order was canceled by system quantity protection.
     */
    CANCELED_BY_SYSTEM_QUANTITY_PROTECTION((short) 42),

    /**
     * Order was canceled because the trader is not allowed to trade with himself.
     */
    SELF_TRADE_PREVENTION((short) 43);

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
