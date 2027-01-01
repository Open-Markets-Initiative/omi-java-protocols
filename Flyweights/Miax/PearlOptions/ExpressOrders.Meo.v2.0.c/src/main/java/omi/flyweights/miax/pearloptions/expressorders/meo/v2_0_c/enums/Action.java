package omi.flyweights.miax.pearloptions.expressorders.meo.v2_0_c.enums;

/**
 * Action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * Set (add or update) ARM or ARM2 settings
     */
    SET('S'),

    /**
     * Delete ARM settings; in the Self-Trade Protection Designation Request, Designate MPID for self-trade protection
     */
    DELETE('D'),

    /**
     * Assign/Reassign an MPID to be an MM in a Product
     */
    ASSIGN('A'),

    /**
     * Unassign
     */
    UNASSIGN('U');

    private static final Action[] BY_WIRE = new Action[256];

    static {
        for (Action value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Action(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Action get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
