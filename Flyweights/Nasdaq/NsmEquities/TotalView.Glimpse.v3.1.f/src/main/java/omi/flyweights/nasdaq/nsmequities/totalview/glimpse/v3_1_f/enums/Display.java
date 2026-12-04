package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_1_f.enums;

/**
 * Denotes which feeds the order is displayable on.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Display {

    /**
     * Displayable order type on all NASDAQ data feeds
     */
    DISPLAYABLE('Y'),

    /**
     * Flash order displayable on TotalView-ITCH only
     */
    FLASH_ORDER('S');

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
