package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Currently set to 0. This field will be used in future releases
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Action {

    /**
     * New
     */
    NEW((short) 1),

    /**
     * Updated (Not used by ASX)
     */
    UPDATED((short) 2),

    /**
     * Canceled
     */
    CANCELED((short) 3);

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
