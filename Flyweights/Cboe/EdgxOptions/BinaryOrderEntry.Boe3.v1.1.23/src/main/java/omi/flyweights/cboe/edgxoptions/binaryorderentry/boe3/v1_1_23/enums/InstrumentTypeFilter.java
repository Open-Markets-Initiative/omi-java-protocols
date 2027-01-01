package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Instrument type filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentTypeFilter {

    /**
     * Cancel both single leg and complex orders (default)
     */
    SINGLE_LEG_AND_COMPLEX_ORDERS('B'),

    /**
     * Cancel single leg orders only
     */
    SINGLE_LEG_ORDERS_ONLY('S'),

    /**
     * Cancel complex orders only
     */
    COMPLEX_ORDERS_ONLY('C');

    private static final InstrumentTypeFilter[] BY_WIRE = new InstrumentTypeFilter[256];

    static {
        for (InstrumentTypeFilter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentTypeFilter(char wire) {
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
    public static InstrumentTypeFilter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
