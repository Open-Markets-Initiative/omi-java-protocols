package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums;

/**
 * An indicator as to whether the trade occurred at the opening or was the first board lot trade of the day.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpeningTrade {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * Default
     */
    NO('N');

    private static final OpeningTrade[] BY_WIRE = new OpeningTrade[256];

    static {
        for (OpeningTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OpeningTrade(char wire) {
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
    public static OpeningTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
