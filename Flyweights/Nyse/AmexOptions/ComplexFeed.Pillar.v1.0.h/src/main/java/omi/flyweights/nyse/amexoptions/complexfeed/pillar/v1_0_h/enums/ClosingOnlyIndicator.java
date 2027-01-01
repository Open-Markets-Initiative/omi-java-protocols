package omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * Closing Only Indicator. NYSE Options Select - for intraday added series, this field will be zeroed out.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ClosingOnlyIndicator {

    /**
     * Normal Series
     */
    NORMAL_SERIES('0'),

    /**
     * Closing Only Series
     */
    CLOSING_ONLY_SERIES('1');

    private static final ClosingOnlyIndicator[] BY_WIRE = new ClosingOnlyIndicator[256];

    static {
        for (ClosingOnlyIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ClosingOnlyIndicator(char wire) {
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
    public static ClosingOnlyIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
