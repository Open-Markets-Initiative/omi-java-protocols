package omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v2_1.enums;

/**
 * Denotes which System Event is used to determine when trading ceases in this symbol.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingType {

    /**
     * Normal Hours
     */
    NORMAL_HOURS('N'),

    /**
     * Late Hours
     */
    LATE_HOURS('L'),

    /**
     * WCO Early Closing
     */
    WCO_EARLY_CLOSING('W');

    private static final ClosingType[] BY_WIRE = new ClosingType[256];

    static {
        for (ClosingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingType(char wire) {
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
    public static ClosingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
