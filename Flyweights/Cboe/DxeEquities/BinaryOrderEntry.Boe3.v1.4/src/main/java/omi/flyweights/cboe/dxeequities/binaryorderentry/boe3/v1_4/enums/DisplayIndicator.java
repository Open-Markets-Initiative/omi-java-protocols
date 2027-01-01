package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.enums;

/**
 * Whether the order is visible
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisplayIndicator {

    /**
     * Visible
     */
    VISIBLE('V'),

    /**
     * Invisible
     */
    INVISIBLE('I');

    private static final DisplayIndicator[] BY_WIRE = new DisplayIndicator[256];

    static {
        for (DisplayIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisplayIndicator(char wire) {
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
    public static DisplayIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
