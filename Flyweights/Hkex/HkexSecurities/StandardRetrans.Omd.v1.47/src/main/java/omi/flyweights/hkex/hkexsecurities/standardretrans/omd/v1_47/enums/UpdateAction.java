package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.enums;

/**
 * Type of market data update action.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UpdateAction {

    /**
     * New
     */
    NEW((short) 0),

    /**
     * Change
     */
    CHANGE((short) 1),

    /**
     * Delete
     */
    DELETE((short) 2),

    /**
     * Orderbook Clear
     */
    ORDERBOOK_CLEAR((short) 74);

    private static final UpdateAction[] BY_WIRE = new UpdateAction[256];

    static {
        for (UpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    UpdateAction(short wire) {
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
    public static UpdateAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
