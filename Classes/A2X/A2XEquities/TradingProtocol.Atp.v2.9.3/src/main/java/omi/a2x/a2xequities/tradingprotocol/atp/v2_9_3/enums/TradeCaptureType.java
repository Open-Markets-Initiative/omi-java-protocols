package omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.enums;

import java.util.Optional;

/**
 * Trade capture type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeCaptureType {

    /**
     * Large in Scale (LS)
     */
    LARGE_IN_SCALE((short) 1, "Large in Scale (LS)"),

    /**
     * Negotiated Benchmark Cross (NBC)
     */
    NEGOTIATED_BENCHMARK_CROSS((short) 3, "Negotiated Benchmark Cross (NBC)"),

    /**
     * Matched Principal (MP)
     */
    MATCHED_PRINCIPAL((short) 5, "Matched Principal (MP)");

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
            case 1 -> Optional.of(LARGE_IN_SCALE);
            case 3 -> Optional.of(NEGOTIATED_BENCHMARK_CROSS);
            case 5 -> Optional.of(MATCHED_PRINCIPAL);
            default -> Optional.empty();
        };
    }
}
