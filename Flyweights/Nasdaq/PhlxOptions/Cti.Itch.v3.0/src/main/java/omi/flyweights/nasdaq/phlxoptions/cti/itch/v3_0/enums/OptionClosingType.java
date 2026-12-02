package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * N = Normal hours, L = Late hours, W = WCO Early Closing at 12:00 Noon (PHLX only), E = Extended Close (ETH edition)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionClosingType {

    /**
     * Normal hours
     */
    NORMAL_HOURS('N'),

    /**
     * Late hours
     */
    LATE_HOURS('L'),

    /**
     * WCO Early Closing at 12:00 Noon (PHLX Only)
     */
    WCO_EARLY_CLOSING('W');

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
