package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the Held values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Held {

    /**
     * Mark order as Not Held
     */
    MARK_ORDER_AS_NOT_HELD('N'),

    /**
     * Mark order as Held Default value is 'N' if the order is direct routed to a Non-PAR Official on the floor.
     */
    MARK_ORDER_AS_HELD('Y');

    private static final Held[] BY_WIRE = new Held[256];

    static {
        for (Held value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Held(char wire) {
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
    public static Held get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
