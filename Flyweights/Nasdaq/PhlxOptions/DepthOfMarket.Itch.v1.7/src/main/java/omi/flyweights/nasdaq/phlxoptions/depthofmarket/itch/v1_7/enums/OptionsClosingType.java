package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_7.enums;

/**
 * Denotes which System Event is used to trigger the option closing process.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionsClosingType {

    /**
     * Normal Hours
     */
    NORMAL('N'),

    /**
     * Late Hours
     */
    LATE('L'),

    /**
     * WCO Early Closing at 12:00 Noon.
     */
    WCO_EARLY_CLOSING('W');

    private static final OptionsClosingType[] BY_WIRE = new OptionsClosingType[256];

    static {
        for (OptionsClosingType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionsClosingType(char wire) {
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
    public static OptionsClosingType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
