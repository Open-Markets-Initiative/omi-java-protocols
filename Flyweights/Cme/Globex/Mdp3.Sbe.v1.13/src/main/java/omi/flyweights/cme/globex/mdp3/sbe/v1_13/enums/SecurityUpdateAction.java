package omi.flyweights.cme.globex.mdp3.sbe.v1_13.enums;

/**
 * Last Security update action on Incremental feed, 'D' or 'M' is used when a mid-week deletion or modification (i.e. extension) occurs
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityUpdateAction {

    /**
     * Add
     */
    ADD('A'),

    /**
     * Delete
     */
    DELETE('D'),

    /**
     * Modify
     */
    MODIFY('M');

    private static final SecurityUpdateAction[] BY_WIRE = new SecurityUpdateAction[256];

    static {
        for (SecurityUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SecurityUpdateAction(char wire) {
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
    public static SecurityUpdateAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
