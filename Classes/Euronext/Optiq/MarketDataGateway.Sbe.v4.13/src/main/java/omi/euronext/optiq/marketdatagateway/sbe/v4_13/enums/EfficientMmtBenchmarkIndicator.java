package omi.euronext.optiq.marketdatagateway.sbe.v4_13.enums;

import java.util.Optional;

/**
 * efficientMMTBenchmarkIndicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EfficientMmtBenchmarkIndicator {

    /**
     * BENC
     */
    BENC('B', "BENC"),

    /**
     * RFPT
     */
    RFPT('S', "RFPT"),

    /**
     * No_Benchmark_or_Reference_Price_Trade
     */
    NO_BENCHMARK_OR_REFERENCE_PRICE_TRADE('-', "No_Benchmark_or_Reference_Price_Trade"),

    /**
     * efficientMMTBenchmarkIndicator
     */
    NO_VALUE('0', "efficientMMTBenchmarkIndicator");

    private final char wire;

    private final String description;

    EfficientMmtBenchmarkIndicator(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<EfficientMmtBenchmarkIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BENC);
            case 'S' -> Optional.of(RFPT);
            case '-' -> Optional.of(NO_BENCHMARK_OR_REFERENCE_PRICE_TRADE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
