package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums;

/**
 * Action on the top of book. The document names this field Action.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TopOfBookAction {

    /**
     * Update
     */
    UPDATE('1'),

    /**
     * Delete
     */
    DELETE('2');

    private static final TopOfBookAction[] BY_WIRE = new TopOfBookAction[256];

    static {
        for (TopOfBookAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TopOfBookAction(char wire) {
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
    public static TopOfBookAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
