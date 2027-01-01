package omi.flyweights.athex.athexderivatives.relaxed.ids.v5_2.enums;

/**
 * Whether the market for the instrument is liquid
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuoteLiquidity {

    /**
     * Liquid market for instrument
     */
    LIQUID_MARKET('1'),

    /**
     * Illiquid market for instrument
     */
    ILLIQUID_MARKET('2');

    private static final QuoteLiquidity[] BY_WIRE = new QuoteLiquidity[256];

    static {
        for (QuoteLiquidity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuoteLiquidity(char wire) {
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
    public static QuoteLiquidity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
