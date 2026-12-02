package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums;

/**
 * Type of market update action. 0 = New 1 = Change 2 = Delete 3 = Max Depth Where Level Update Action = 3 (Max Depth), the following fields will have a zero (0) value: • Level Update • Entry Type • Price • Quantity.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LevelUpdateAction {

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
     * Max Depth
     */
    MAX_DEPTH((short) 3);

    private static final LevelUpdateAction[] BY_WIRE = new LevelUpdateAction[256];

    static {
        for (LevelUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LevelUpdateAction(short wire) {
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
    public static LevelUpdateAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
