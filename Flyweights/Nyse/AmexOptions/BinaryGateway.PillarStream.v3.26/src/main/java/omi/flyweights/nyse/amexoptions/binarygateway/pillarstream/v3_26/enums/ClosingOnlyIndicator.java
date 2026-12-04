package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_26.enums;

/**
 * Indicates whether the series is closing-only
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClosingOnlyIndicator {

    /**
     * Standard series
     */
    STANDARD_SERIES((short) 0),

    /**
     * Closing-only series
     */
    CLOSING_ONLY_SERIES((short) 1);

    private static final ClosingOnlyIndicator[] BY_WIRE = new ClosingOnlyIndicator[256];

    static {
        for (ClosingOnlyIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClosingOnlyIndicator(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ClosingOnlyIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
