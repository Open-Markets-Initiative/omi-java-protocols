package omi.euronext.optiq.marketdatagateway.sbe.v5_24.enums;

import java.util.Optional;

/**
 * transactionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionType {

    /**
     * Plain_Vanilla_Trade
     */
    PLAIN_VANILLA_TRADE((short) 1, "Plain_Vanilla_Trade"),

    /**
     * Dark_Trade
     */
    DARK_TRADE((short) 2, "Dark_Trade"),

    /**
     * Benchmark_Trade
     */
    BENCHMARK_TRADE((short) 3, "Benchmark_Trade"),

    /**
     * Technical_Trade
     */
    TECHNICAL_TRADE((short) 4, "Technical_Trade"),

    /**
     * Giveup_Givein_Trade
     */
    GIVEUP_GIVEIN_TRADE((short) 5, "Giveup_Givein_Trade"),

    /**
     * Ex_Cum_dividend_Trade
     */
    EX_CUM_DIVIDEND_TRADE((short) 6, "Ex_Cum_dividend_Trade"),

    /**
     * Trade_With_Condition
     */
    TRADE_WITH_CONDITION((short) 7, "Trade_With_Condition"),

    /**
     * Summary_Report
     */
    SUMMARY_REPORT((short) 15, "Summary_Report"),

    /**
     * transactionType
     */
    NO_VALUE((short) 255, "transactionType");

    private final short wire;

    private final String description;

    TransactionType(short wire, String description) {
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
    public static Optional<TransactionType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(PLAIN_VANILLA_TRADE);
            case 2 -> Optional.of(DARK_TRADE);
            case 3 -> Optional.of(BENCHMARK_TRADE);
            case 4 -> Optional.of(TECHNICAL_TRADE);
            case 5 -> Optional.of(GIVEUP_GIVEIN_TRADE);
            case 6 -> Optional.of(EX_CUM_DIVIDEND_TRADE);
            case 7 -> Optional.of(TRADE_WITH_CONDITION);
            case 15 -> Optional.of(SUMMARY_REPORT);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
