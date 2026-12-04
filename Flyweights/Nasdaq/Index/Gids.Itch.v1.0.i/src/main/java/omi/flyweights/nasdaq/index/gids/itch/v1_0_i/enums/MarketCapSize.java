package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * The Index market capitalization size for the Instrument ID. Refer to Appendix A for allowable values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCapSize {

    /**
     * Not Specified
     */
    NOT_SPECIFIED(' '),

    /**
     * All
     */
    ALL('A'),

    /**
     * Large
     */
    LARGE('L'),

    /**
     * Mid
     */
    MID('M'),

    /**
     * Small
     */
    SMALL('S'),

    /**
     * Large And Mid
     */
    LARGE_AND_MID('X'),

    /**
     * Mid And Small
     */
    MID_AND_SMALL('Y');

    private static final MarketCapSize[] BY_WIRE = new MarketCapSize[256];

    static {
        for (MarketCapSize value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCapSize(char wire) {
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
    public static MarketCapSize get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
