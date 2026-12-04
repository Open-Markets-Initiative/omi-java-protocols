package omi.flyweights.miax.miaxoptions.clearingtradedrop.ctd.v1_3_a.enums;

/**
 * Directed Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectedStatus {

    /**
     * Externally Directed
     */
    EXTERNALLY_DIRECTED('E'),

    /**
     * Non Directed
     */
    NON_DIRECTED('N'),

    /**
     * Dfc Invalid
     */
    DFC_INVALID('X');

    private static final DirectedStatus[] BY_WIRE = new DirectedStatus[256];

    static {
        for (DirectedStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DirectedStatus(char wire) {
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
    public static DirectedStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
