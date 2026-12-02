package omi.flyweights.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

/**
 * Reference Price Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferencePriceIndicator {

    /**
     * Benchmark Trade Benc
     */
    BENCHMARK_TRADE_BENC('B'),

    /**
     * Reference Price Trade Rfpt
     */
    REFERENCE_PRICE_TRADE_RFPT('S'),

    /**
     * Benchmark Trade Benc Portfolio Transaction Port Contingent Transaction Cont
     */
    BENCHMARK_TRADE_BENC_PORTFOLIO_TRANSACTION_PORT_CONTINGENT_TRANSACTION_CONT('O'),

    /**
     * Portfolio Transaction Port Contingent Transaction Cont
     */
    PORTFOLIO_TRANSACTION_PORT_CONTINGENT_TRANSACTION_CONT('N'),

    /**
     * Benchmark Trade Benc Contingent Transaction Cont
     */
    BENCHMARK_TRADE_BENC_CONTINGENT_TRANSACTION_CONT('M'),

    /**
     * Benchmark Trade Benc Portfolio Transaction Port
     */
    BENCHMARK_TRADE_BENC_PORTFOLIO_TRANSACTION_PORT('Y'),

    /**
     * Contingent Transaction Cont
     */
    CONTINGENT_TRANSACTION_CONT('C'),

    /**
     * Portfolio Transaction Port
     */
    PORTFOLIO_TRANSACTION_PORT('P'),

    /**
     * Market Closing Price Clse
     */
    MARKET_CLOSING_PRICE_CLSE('1'),

    /**
     * Market Closing Price Clse Portfolio Transaction Port
     */
    MARKET_CLOSING_PRICE_CLSE_PORTFOLIO_TRANSACTION_PORT('2'),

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
