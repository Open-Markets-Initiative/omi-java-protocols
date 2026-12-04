package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Benchmark / Reference Price Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtBenchmarkReferencePriceIndicator {

    /**
     * B = Benchmark Trade
     */
    BENCHMARK_TRADE((short) 1),

    /**
     * S = Reference Price Trade
     */
    REFERENCE_PRICE_TRADE((short) 2),

    /**
     * - = No Benchmark or Reference Price Trade
     */
    NO_BENCHMARKOR_REFERENCE_PRICE_TRADE((short) 3);

    private static final MmtBenchmarkReferencePriceIndicator[] BY_WIRE = new MmtBenchmarkReferencePriceIndicator[256];

    static {
        for (MmtBenchmarkReferencePriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtBenchmarkReferencePriceIndicator(short wire) {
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
    public static MmtBenchmarkReferencePriceIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
