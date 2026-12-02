package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.enums;

/**
 * Instrument type filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentTypeFilter {

    /**
     * Both Simple And Complex Orders
     */
    BOTH_SIMPLE_AND_COMPLEX_ORDERS('B'),

    /**
     * Simple Orders Only
     */
    SIMPLE_ORDERS_ONLY('S'),

    /**
     * Spread Orders Only
     */
    SPREAD_ORDERS_ONLY('C');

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
