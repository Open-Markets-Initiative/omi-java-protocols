package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_36.enums;

/**
 * Indicates status of client position in a trade resulting from the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenClose {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Close
     */
    CLOSE('C'),

    /**
     * None
     */
    NONE('N'),

    /**
     * NULL (0x00), None
     */
    NONE_NULL('0');

    private static final OpenClose[] BY_WIRE = new OpenClose[256];

    static {
        for (OpenClose value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpenClose(char wire) {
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
    public static OpenClose get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
