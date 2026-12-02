package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Market model typology level 3.5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransactionTypeBenchmarkOrReferencePriceIndicator {

    /**
     * Benchmark Trade
     */
    BENCHMARK_TRADE('B'),

    /**
     * Reference Price Trade
     */
    REFERENCE_PRICE_TRADE('S'),

    /**
     * Not A Benchmark Or Reference Price Trade
     */
    NOT_A_BENCHMARK_OR_REFERENCE_PRICE_TRADE('-');

    private static final TransactionTypeBenchmarkOrReferencePriceIndicator[] BY_WIRE = new TransactionTypeBenchmarkOrReferencePriceIndicator[256];

    static {
        for (TransactionTypeBenchmarkOrReferencePriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransactionTypeBenchmarkOrReferencePriceIndicator(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TransactionTypeBenchmarkOrReferencePriceIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
