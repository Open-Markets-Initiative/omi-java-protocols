package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.enums;

/**
 * Indicates the order condition
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderCondition {

    /**
     * Non Conditional
     */
    NON_CONDITIONAL((short) 0),

    /**
     * On Open
     */
    ON_OPEN((short) 2),

    /**
     * On Close
     */
    ON_CLOSE((short) 4),

    /**
     * Funari
     */
    FUNARI((short) 6);

    private static final OrderCondition[] BY_WIRE = new OrderCondition[256];

    static {
        for (OrderCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrderCondition(short wire) {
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
    public static OrderCondition get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
