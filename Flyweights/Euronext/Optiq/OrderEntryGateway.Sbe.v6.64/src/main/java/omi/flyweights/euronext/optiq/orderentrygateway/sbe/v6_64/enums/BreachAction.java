package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums;

/**
 * breachAction
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BreachAction {

    /**
     * Ignore
     */
    IGNORE((short) 0),

    /**
     * Pull
     */
    PULL((short) 1),

    /**
     * breachAction
     */
    NO_VALUE((short) 255);

    private static final BreachAction[] BY_WIRE = new BreachAction[256];

    static {
        for (BreachAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BreachAction(short wire) {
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
    public static BreachAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
