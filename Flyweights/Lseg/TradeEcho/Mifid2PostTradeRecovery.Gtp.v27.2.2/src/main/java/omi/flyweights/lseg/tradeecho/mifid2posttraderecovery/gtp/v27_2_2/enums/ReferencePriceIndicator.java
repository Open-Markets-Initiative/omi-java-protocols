package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v27_2_2.enums;

/**
 * Reference price indicator short code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferencePriceIndicator {

    /**
     * Benchmark Trade
     */
    BENCHMARK_TRADE('B'),

    /**
     * Reference Price Trade
     */
    REFERENCE_PRICE_TRADE('S'),

    /**
     * Benchmark Trade And Portfolio Transaction And Contingent Transaction
     */
    BENCHMARK_TRADE_AND_PORTFOLIO_TRANSACTION_AND_CONTINGENT_TRANSACTION('O'),

    /**
     * Portfolio Transaction And Contingent Transaction
     */
    PORTFOLIO_TRANSACTION_AND_CONTINGENT_TRANSACTION('N'),

    /**
     * Benchmark Trade And Contingent Transaction
     */
    BENCHMARK_TRADE_AND_CONTINGENT_TRANSACTION('M'),

    /**
     * Benchmark Trade And Portfolio Transaction
     */
    BENCHMARK_TRADE_AND_PORTFOLIO_TRANSACTION('Y'),

    /**
     * Contingent Transaction
     */
    CONTINGENT_TRANSACTION('C'),

    /**
     * Portfolio Transaction
     */
    PORTFOLIO_TRANSACTION('P'),

    /**
     * Market Closing Price
     */
    MARKET_CLOSING_PRICE('1'),

    /**
     * Market Closing Price And Portfolio Transaction
     */
    MARKET_CLOSING_PRICE_AND_PORTFOLIO_TRANSACTION('2'),

    /**
     * Reference Price Trade And Market Closing Price
     */
    REFERENCE_PRICE_TRADE_AND_MARKET_CLOSING_PRICE('6'),

    /**
     * Not A Reference Price Trade
     */
    NOT_A_REFERENCE_PRICE_TRADE('-');

    private static final ReferencePriceIndicator[] BY_WIRE = new ReferencePriceIndicator[256];

    static {
        for (ReferencePriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReferencePriceIndicator(char wire) {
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
    public static ReferencePriceIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
