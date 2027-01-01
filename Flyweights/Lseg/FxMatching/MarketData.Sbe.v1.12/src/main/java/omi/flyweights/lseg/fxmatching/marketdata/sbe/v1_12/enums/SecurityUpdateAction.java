package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums;

/**
 * Security update action
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SecurityUpdateAction {

    /**
     * New
     */
    ADD('A'),

    /**
     * Delete
     */
    DELETE('D'),

    /**
     * Change
     */
    MODIFY('M'),

    /**
     * None
     */
    NOCHANGE('N');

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
