package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_69.enums;

/**
 * orderEventType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderEventType {

    /**
     * New
     */
    NEW((short) 1),

    /**
     * Modify
     */
    MODIFY((short) 2),

    /**
     * Fill
     */
    FILL((short) 3),

    /**
     * Cancel
     */
    CANCEL((short) 4),

    /**
     * Reject
     */
    REJECT((short) 5),

    /**
     * Trigger
     */
    TRIGGER((short) 6),

    /**
     * Refill
     */
    REFILL((short) 7),

    /**
     * MTL
     */
    MTL((short) 8),

    /**
     * VFA_VFC
     */
    VFA_VFC((short) 9),

    /**
     * CollarBreach
     */
    COLLAR_BREACH((short) 10),

    /**
     * GTC_GTD_Reload
     */
    GTC_GTD_RELOAD((short) 11),

    /**
     * Open_Order_Request
     */
    OPEN_ORDER_REQUEST((short) 12),

    /**
     * Expired_Reload
     */
    EXPIRED_RELOAD((short) 13),

    /**
     * Killed_by_Corporate_Event_Reload
     */
    KILLED_BY_CORPORATE_EVENT_RELOAD((short) 14),

    /**
     * Ownership_Request
     */
    OWNERSHIP_REQUEST((short) 15),

    /**
     * Implicit
     */
    IMPLICIT((short) 18),

    /**
     * Routed
     */
    ROUTED((short) 19),

    /**
     * Routed_New
     */
    ROUTED_NEW((short) 20),

    /**
     * Routed_Fill
     */
    ROUTED_FILL((short) 21),

    /**
     * Routed_Cancel
     */
    ROUTED_CANCEL((short) 22),

    /**
     * Move_Dark_to_COB
     */
    MOVE_DARK_TO_COB((short) 23),

    /**
     * Parked
     */
    PARKED((short) 24);

    private static final OrderEventType[] BY_WIRE = new OrderEventType[256];

    static {
        for (OrderEventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderEventType(short wire) {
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
    public static OrderEventType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
