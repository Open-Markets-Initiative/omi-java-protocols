package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_16.enums;

/**
 * transactionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionType {

    /**
     * Plain_Vanilla_Trade
     */
    PLAIN_VANILLA_TRADE((short) 1),

    /**
     * Dark_Trade
     */
    DARK_TRADE((short) 2),

    /**
     * Benchmark_Trade
     */
    BENCHMARK_TRADE((short) 3),

    /**
     * Technical_Trade
     */
    TECHNICAL_TRADE((short) 4),

    /**
     * Giveup_Givein_Trade
     */
    GIVEUP_GIVEIN_TRADE((short) 5),

    /**
     * Ex_Cum_dividend_Trade
     */
    EX_CUM_DIVIDEND_TRADE((short) 6),

    /**
     * Trade_With_Condition
     */
    TRADE_WITH_CONDITION((short) 7),

    /**
     * Summary_Report
     */
    SUMMARY_REPORT((short) 15),

    /**
     * transactionType
     */
    NO_VALUE((short) 255);

    private static final TransactionType[] BY_WIRE = new TransactionType[256];

    static {
        for (TransactionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TransactionType(short wire) {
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
    public static TransactionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
