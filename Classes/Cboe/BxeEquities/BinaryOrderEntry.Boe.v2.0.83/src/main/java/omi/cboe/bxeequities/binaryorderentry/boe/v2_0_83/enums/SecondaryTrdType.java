package omi.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums;

import java.util.Optional;

/**
 * Defines the SecondaryTrdType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SecondaryTrdType {

    /**
     * Benchmark Trade (BENC)
     */
    BENCHMARK_TRADE((short) 64, "Benchmark Trade (BENC)"),

    /**
     * Portfolio Trade (PORT) - Effective 1 December 2025, on BXE and CXE, if this is set for a RTS 2 non-equity Package Trade (Transaction Category = Z), the PORT value will be ignored, as TPAC and PORT are mutually exclusive.
     */
    PORTFOLIO_TRADE((short) 50, "Portfolio Trade (PORT) - Effective 1 December 2025, on BXE and CXE, if this is set for a RTS 2 non-equity Package Trade (Transaction Category = Z), the PORT value will be ignored, as TPAC and PORT are mutually exclusive."),

    /**
     * RFMD Give-up Trade (GIVE)
     */
    RFMD_GIVE_UP_TRADE((short) 61, "RFMD Give-up Trade (GIVE)"),

    /**
     * Contingent Transaction (CONT)
     */
    CONTINGENT_TRANSACTION((short) 65, "Contingent Transaction (CONT)"),

    /**
     * Benchmark Transactions Executed At the Market Close Price (CLSE) (Only supported on BXE and CXE)
     */
    BENCHMARK_TRANSACTIONS_EXECUTED_AT_THE_MARKET_CLOSE_PRICE((short) 67, "Benchmark Transactions Executed At the Market Close Price (CLSE) (Only supported on BXE and CXE)");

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
        return switch (wire) {
            case 64 -> Optional.of(BENCHMARK_TRADE);
            case 50 -> Optional.of(PORTFOLIO_TRADE);
            case 61 -> Optional.of(RFMD_GIVE_UP_TRADE);
            case 65 -> Optional.of(CONTINGENT_TRANSACTION);
            case 67 -> Optional.of(BENCHMARK_TRANSACTIONS_EXECUTED_AT_THE_MARKET_CLOSE_PRICE);
            default -> Optional.empty();
        };
    }
}
