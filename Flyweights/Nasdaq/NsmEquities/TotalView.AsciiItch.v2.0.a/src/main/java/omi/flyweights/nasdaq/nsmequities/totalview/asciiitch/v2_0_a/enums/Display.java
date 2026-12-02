package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0_a.enums;

/**
 * Attributable orders will have an extra 4 bytes added to the end of this message, revealing the MMID of the firm that entered this order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Display {

    /**
     * Displayed in the quote
     */
    DISPLAYED('Y'),

    /**
     * Attributable order, the MMID follows
     */
    ATTRIBUTABLE('A');

    private static final Display[] BY_WIRE = new Display[256];

    static {
        for (Display value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Display(char wire) {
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
    public static Display get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
