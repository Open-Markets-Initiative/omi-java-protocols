package omi.cboe.cxeequities.binaryorderentry.boe.v2_0_56.enums;

import java.util.Optional;

/**
 * Defines the SecondaryTrdType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecondaryTrdType {

    /**
     * Benchmark Trade
     */
    BENCHMARK_TRADE((short) 64, "Benchmark Trade");

    private final short wire;

    private final String description;

    SecondaryTrdType(short wire, String description) {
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
    public static Optional<SecondaryTrdType> fromWire(short wire) {
        return wire == 64 ? Optional.of(BENCHMARK_TRADE) : Optional.empty();
    }
}
