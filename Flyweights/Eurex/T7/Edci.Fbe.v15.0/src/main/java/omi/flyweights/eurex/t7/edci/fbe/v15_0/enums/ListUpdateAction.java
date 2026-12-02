package omi.flyweights.eurex.t7.edci.fbe.v15_0.enums;

/**
 * Defines the ListUpdateAction values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListUpdateAction {

    /**
     * Add (Invocation)
     */
    ADD('A'),

    /**
     * Delete (Release)
     */
    DELETE('D');

    private static final ListUpdateAction[] BY_WIRE = new ListUpdateAction[256];

    static {
        for (ListUpdateAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListUpdateAction(char wire) {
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
    public static ListUpdateAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
