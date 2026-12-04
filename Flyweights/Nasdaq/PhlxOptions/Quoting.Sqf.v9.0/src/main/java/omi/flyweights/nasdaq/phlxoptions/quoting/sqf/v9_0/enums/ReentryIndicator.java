package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums;

/**
 * N=Normal, R=Re-entry
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReentryIndicator {

    /**
     * Normal (Not Applicable on complex quotes)
     */
    NORMAL('N'),

    /**
     * Re-entry
     */
    REENTRY('R');

    private static final ReentryIndicator[] BY_WIRE = new ReentryIndicator[256];

    static {
        for (ReentryIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReentryIndicator(char wire) {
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
    public static ReentryIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
