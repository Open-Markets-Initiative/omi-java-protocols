package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v2_0.enums;

/**
 * "Y" = displayed in the quote. The "S" value is no longer supported as of the NASDAQ/INET merger.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Display {

    /**
     * Displayed in the quote
     */
    DISPLAYED('Y');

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
