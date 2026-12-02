package omi.flyweights.cme.globex.mdp3.sbe.v1_11.enums;

/**
 * Order book update action to be applied to the order referenced by OrderID
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderUpdateAction {

    /**
     * New
     */
    NEW((short) 0),

    /**
     * Update
     */
    UPDATE((short) 1),

    /**
     * Delete
     */
    DELETE((short) 2);

    private static final OrderUpdateAction[] BY_WIRE = new OrderUpdateAction[256];

    static {
        for (OrderUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderUpdateAction(short wire) {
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
    public static OrderUpdateAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
