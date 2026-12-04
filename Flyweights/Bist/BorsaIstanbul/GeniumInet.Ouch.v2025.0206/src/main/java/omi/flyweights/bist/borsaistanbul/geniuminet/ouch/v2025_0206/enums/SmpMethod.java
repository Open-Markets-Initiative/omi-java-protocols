package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums;

/**
 * Indicates the action that should be undertaken by the trading system in case of a potential self-match
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SmpMethod {

    /**
     * Empty
     */
    EMPTY((short) 0),

    /**
     * Cancel Aggressive
     */
    CANCEL_AGGRESSIVE((short) 1),

    /**
     * Cancel Passive
     */
    CANCEL_PASSIVE((short) 2),

    /**
     * Cancel Both
     */
    CANCEL_BOTH((short) 3);

    private static final SmpMethod[] BY_WIRE = new SmpMethod[256];

    static {
        for (SmpMethod value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SmpMethod(short wire) {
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
    public static SmpMethod get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
