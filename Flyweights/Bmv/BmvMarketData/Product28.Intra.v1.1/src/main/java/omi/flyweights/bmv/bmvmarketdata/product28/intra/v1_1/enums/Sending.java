package omi.flyweights.bmv.bmvmarketdata.product28.intra.v1_1.enums;

/**
 * A: Preopening C: After closing
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Sending {

    /**
     * Preopening
     */
    PREOPENING('A'),

    /**
     * After Closing
     */
    AFTER_CLOSING('C');

    private static final Sending[] BY_WIRE = new Sending[256];

    static {
        for (Sending value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Sending(char wire) {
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
    public static Sending get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
