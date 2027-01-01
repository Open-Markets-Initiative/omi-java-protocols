package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_30.enums;

/**
 * Defines the SecondaryTrdType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecondaryTrdType {

    /**
     * Benchmark Trade
     */
    BENCHMARK_TRADE((short) 64);

    private static final SecondaryTrdType[] BY_WIRE = new SecondaryTrdType[256];

    static {
        for (SecondaryTrdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SecondaryTrdType(short wire) {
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
    public static SecondaryTrdType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
