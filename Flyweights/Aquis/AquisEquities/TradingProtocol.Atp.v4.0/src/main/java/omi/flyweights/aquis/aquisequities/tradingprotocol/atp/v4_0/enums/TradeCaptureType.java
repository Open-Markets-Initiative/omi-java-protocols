package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.enums;

/**
 * Trade capture type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCaptureType {

    /**
     * LIS Cross
     */
    LIS_CROSS((short) 1),

    /**
     * LIS Cross (No Clearing)
     */
    LIS_CROSS_NO_CLEARING((short) 2),

    /**
     * VWAP Benchmark Cross
     */
    VWAP_BENCHMARK_CROSS((short) 3),

    /**
     * VWAP Benchmark Cross (No Clearing)
     */
    VWAP_BENCHMARK_CROSS_NO_CLEARING((short) 4),

    /**
     * TWAP Benchmark Cross
     */
    TWAP_BENCHMARK_CROSS((short) 5),

    /**
     * TWAP Benchmark Cross (No Clearing)
     */
    TWAP_BENCHMARK_CROSS_NO_CLEARING((short) 6);

    private static final TradeCaptureType[] BY_WIRE = new TradeCaptureType[256];

    static {
        for (TradeCaptureType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeCaptureType(short wire) {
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
    public static TradeCaptureType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
