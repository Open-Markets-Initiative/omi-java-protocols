package omi.flyweights.asx.asxsecurities.trade.ouch.v4_0.enums;

/**
 * The reason for the cancellation.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Reason {

    /**
     * Cancelled by user
     */
    CANCELLED_BY_USER((short) 1),

    /**
     * Order inactivated due to connection loss
     */
    ORDER_INACTIVATED_DUE_TO_CONNECTION_LOSS((short) 4),

    /**
     * Fill and Kill order that was deleted in an auction
     */
    FILL_AND_KILL_ORDER_DELETED_IN_AUCTION((short) 9),

    /**
     * Order deleted by ASX on behalf of the customer
     */
    ORDER_DELETED_BY_ASX((short) 10),

    /**
     * Deleted by system due to instrument session change
     */
    DELETED_DUE_TO_SESSION_CHANGE((short) 20),

    /**
     * Inactivated by system due to instrument session change
     */
    INACTIVATED_DUE_TO_SESSION_CHANGE((short) 21),

    /**
     * Inactivated Day order
     */
    INACTIVATED_DAY_ORDER((short) 24),

    /**
     * Mass cancelled by user
     */
    MASS_CANCELLED_BY_USER((short) 101);

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Reason(short wire) {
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
    public static Reason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
