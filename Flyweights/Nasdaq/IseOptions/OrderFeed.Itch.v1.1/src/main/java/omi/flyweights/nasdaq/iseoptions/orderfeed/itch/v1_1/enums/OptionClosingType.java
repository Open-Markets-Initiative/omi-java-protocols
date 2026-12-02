package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums;

/**
 * Denotes which System Event is used to determine when trading ceases in this symbol.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionClosingType {

    /**
     * Normal Hours
     */
    NORMAL('N'),

    /**
     * Late Hours
     */
    LATE('L');

    private static final OptionClosingType[] BY_WIRE = new OptionClosingType[256];

    static {
        for (OptionClosingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionClosingType(char wire) {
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
    public static OptionClosingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
