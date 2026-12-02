package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums;

/**
 * Closing position of the option
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingOnly {

    /**
     * Closing Position Only
     */
    CLOSING_POSITION_ONLY('Y'),

    /**
     * Not Closing Position Only
     */
    NOT_CLOSING_POSITION_ONLY('N');

    private static final ClosingOnly[] BY_WIRE = new ClosingOnly[256];

    static {
        for (ClosingOnly value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingOnly(char wire) {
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
    public static ClosingOnly get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
