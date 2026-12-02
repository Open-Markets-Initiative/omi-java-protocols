package omi.flyweights.cboe.bxeequities.multicastdepthofbook.pitch.v6_15.enums;

/**
 * MMT Level 3.5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BenchmarkIndicator {

    /**
     * Benchmark Trade If Optionally Set By Reporting Party
     */
    BENCHMARK_TRADE_IF_OPTIONALLY_SET_BY_REPORTING_PARTY('B'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-');

    private static final BenchmarkIndicator[] BY_WIRE = new BenchmarkIndicator[256];

    static {
        for (BenchmarkIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BenchmarkIndicator(char wire) {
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
    public static BenchmarkIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
