package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_a.enums;

/**
 * ‘B’ – Block only The system will reject all new
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Action {

    /**
     * The system will reject all new orders
     */
    BLOCK_ONLY('B'),

    /**
     * The system will mass-cancel all open orders, new orders can be accepted
     */
    MASS_CANCEL_ONLY('M'),

    /**
     * Block And Mass Cancel
     */
    BLOCK_AND_MASS_CANCEL('X'),

    /**
     * Remove Blocking For The Specified Scope
     */
    REMOVE_BLOCKING_FOR_THE_SPECIFIED_SCOPE('R');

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
