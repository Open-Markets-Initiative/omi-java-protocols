package omi.aquis.aquisequities.tradingprotocol.atp.v4_2.enums;

import java.util.Optional;

/**
 * Trade capture type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCaptureType {

    /**
     * LIS Cross
     */
    LIS_CROSS((short) 1, "LIS Cross"),

    /**
     * LIS Cross (No Clearing)
     */
    LIS_CROSS_NO_CLEARING((short) 2, "LIS Cross (No Clearing)"),

    /**
     * VWAP Benchmark Cross
     */
    VWAP_BENCHMARK_CROSS((short) 3, "VWAP Benchmark Cross"),

    /**
     * VWAP Benchmark Cross (No Clearing)
     */
    VWAP_BENCHMARK_CROSS_NO_CLEARING((short) 4, "VWAP Benchmark Cross (No Clearing)"),

    /**
     * TWAP Benchmark Cross
     */
    TWAP_BENCHMARK_CROSS((short) 5, "TWAP Benchmark Cross"),

    /**
     * TWAP Benchmark Cross (No Clearing)
     */
    TWAP_BENCHMARK_CROSS_NO_CLEARING((short) 6, "TWAP Benchmark Cross (No Clearing)");

    private final short wire;

    private final String description;

    TradeCaptureType(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TradeCaptureType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(LIS_CROSS);
            case 2 -> Optional.of(LIS_CROSS_NO_CLEARING);
            case 3 -> Optional.of(VWAP_BENCHMARK_CROSS);
            case 4 -> Optional.of(VWAP_BENCHMARK_CROSS_NO_CLEARING);
            case 5 -> Optional.of(TWAP_BENCHMARK_CROSS);
            case 6 -> Optional.of(TWAP_BENCHMARK_CROSS_NO_CLEARING);
            default -> Optional.empty();
        };
    }
}
