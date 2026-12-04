package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * The action for the Market Maker command request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Action {

    /**
     * Change To Hybrid Buy Only
     */
    CHANGE_TO_HYBRID_BUY_ONLY((short) 1),

    /**
     * Change To Knock Out
     */
    CHANGE_TO_KNOCK_OUT((short) 2),

    /**
     * Revoke Knock Out
     */
    REVOKE_KNOCK_OUT((short) 3);

    private static final Action[] BY_WIRE = new Action[256];

    static {
        for (Action value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Action(short wire) {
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
    public static Action get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
