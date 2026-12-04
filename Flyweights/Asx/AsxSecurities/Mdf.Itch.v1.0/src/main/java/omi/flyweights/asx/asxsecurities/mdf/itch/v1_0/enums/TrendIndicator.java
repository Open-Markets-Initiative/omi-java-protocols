package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Trend indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TrendIndicator {

    /**
     * No Change
     */
    NO_CHANGE('N'),

    /**
     * Up
     */
    UP('U'),

    /**
     * Down
     */
    DOWN('D'),

    /**
     * Unset/No trend available
     */
    NO_TREND_AVAILABLE(' ');

    private static final TrendIndicator[] BY_WIRE = new TrendIndicator[256];

    static {
        for (TrendIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TrendIndicator(char wire) {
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
    public static TrendIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
