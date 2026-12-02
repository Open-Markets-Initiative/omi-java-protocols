package omi.flyweights.cboe.c1options.marketlevel2.csm.v1_0_4.enums;

/**
 * Refresh Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshIndicator {

    /**
     * Mandatory refresh by all recipients. Snapshot must be processed.
     */
    MANDATORY_REFRESH('Y'),

    /**
     * Process if necessary
     */
    PROCESS_IF_NECESSARY('N');

    private static final RefreshIndicator[] BY_WIRE = new RefreshIndicator[256];

    static {
        for (RefreshIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RefreshIndicator(char wire) {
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
    public static RefreshIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
