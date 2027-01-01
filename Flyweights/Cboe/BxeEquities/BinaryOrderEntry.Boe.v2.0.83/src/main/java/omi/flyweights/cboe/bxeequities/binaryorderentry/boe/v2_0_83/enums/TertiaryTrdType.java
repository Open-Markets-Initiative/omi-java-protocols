package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * Defines the TertiaryTrdType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TertiaryTrdType {

    /**
     * Benchmark Trade (BENC)
     */
    BENCHMARK_TRADE((short) 64),

    /**
     * Portfolio Trade (PORT) - Effective 1 December 2025, on BXE and CXE, if this is set for a RTS 2 non-equity Package Trade (Transaction Category = Z), the PORT value will be ignored, as TPAC and PORT are mutually exclusive.
     */
    PORTFOLIO_TRADE((short) 50),

    /**
     * RFMD Give-up Trade (GIVE)
     */
    RFMD_GIVE_UP_TRADE((short) 61),

    /**
     * Contingent Transaction (CONT)
     */
    CONTINGENT_TRANSACTION((short) 65),

    /**
     * Benchmark Transactions Executed At the Market Close Price (CLSE) (Only supported on BXE and CXE)
     */
    BENCHMARK_TRANSACTIONS_EXECUTED_AT_THE_MARKET_CLOSE_PRICE((short) 67);

    private static final TertiaryTrdType[] BY_WIRE = new TertiaryTrdType[256];

    static {
        for (TertiaryTrdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TertiaryTrdType(short wire) {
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
    public static TertiaryTrdType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
