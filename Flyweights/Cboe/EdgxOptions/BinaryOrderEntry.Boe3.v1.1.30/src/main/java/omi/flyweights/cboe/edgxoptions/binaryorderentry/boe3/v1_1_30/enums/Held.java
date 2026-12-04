package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_30.enums;

/**
 * Indicates if order should be designated as 'Held' upon order entry
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Held {

    /**
     * Mark Order As Not Held
     */
    MARK_ORDER_AS_NOT_HELD('N'),

    /**
     * Mark Order As Held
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
