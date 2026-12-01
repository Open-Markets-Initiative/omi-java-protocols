package omi.lseg.tradeecho.mifid2posttraderecovery.gtp.v24_4.enums;

import java.util.Optional;

/**
 * Reference Price Indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferencePriceIndicator {

    /**
     * Benchmark Trade Benc
     */
    BENCHMARK_TRADE_BENC('B', "Benchmark Trade Benc"),

    /**
     * Reference Price Trade Rfpt
     */
    REFERENCE_PRICE_TRADE_RFPT('S', "Reference Price Trade Rfpt"),

    /**
     * Benchmark Trade Benc Portfolio Transaction Port Contingent Transaction Cont
     */
    BENCHMARK_TRADE_BENC_PORTFOLIO_TRANSACTION_PORT_CONTINGENT_TRANSACTION_CONT('O', "Benchmark Trade Benc Portfolio Transaction Port Contingent Transaction Cont"),

    /**
     * Portfolio Transaction Port Contingent Transaction Cont
     */
    PORTFOLIO_TRANSACTION_PORT_CONTINGENT_TRANSACTION_CONT('N', "Portfolio Transaction Port Contingent Transaction Cont"),

    /**
     * Benchmark Trade Benc Contingent Transaction Cont
     */
    BENCHMARK_TRADE_BENC_CONTINGENT_TRANSACTION_CONT('M', "Benchmark Trade Benc Contingent Transaction Cont"),

    /**
     * Benchmark Trade Benc Portfolio Transaction Port
     */
    BENCHMARK_TRADE_BENC_PORTFOLIO_TRANSACTION_PORT('Y', "Benchmark Trade Benc Portfolio Transaction Port"),

    /**
     * Contingent Transaction Cont
     */
    CONTINGENT_TRANSACTION_CONT('C', "Contingent Transaction Cont"),

    /**
     * Portfolio Transaction Port
     */
    PORTFOLIO_TRANSACTION_PORT('P', "Portfolio Transaction Port"),

    /**
     * Market Closing Price Clse
     */
    MARKET_CLOSING_PRICE_CLSE('1', "Market Closing Price Clse"),

    /**
     * Market Closing Price Clse Portfolio Transaction Port
     */
    MARKET_CLOSING_PRICE_CLSE_PORTFOLIO_TRANSACTION_PORT('2', "Market Closing Price Clse Portfolio Transaction Port"),

    /**
     * Not A Reference Price Trade
     */
    NOT_A_REFERENCE_PRICE_TRADE('-', "Not A Reference Price Trade");

    private final char wire;

    private final String description;

    ReferencePriceIndicator(char wire, String description) {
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
    public static Optional<ReferencePriceIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BENCHMARK_TRADE_BENC);
            case 'S' -> Optional.of(REFERENCE_PRICE_TRADE_RFPT);
            case 'O' -> Optional.of(BENCHMARK_TRADE_BENC_PORTFOLIO_TRANSACTION_PORT_CONTINGENT_TRANSACTION_CONT);
            case 'N' -> Optional.of(PORTFOLIO_TRANSACTION_PORT_CONTINGENT_TRANSACTION_CONT);
            case 'M' -> Optional.of(BENCHMARK_TRADE_BENC_CONTINGENT_TRANSACTION_CONT);
            case 'Y' -> Optional.of(BENCHMARK_TRADE_BENC_PORTFOLIO_TRANSACTION_PORT);
            case 'C' -> Optional.of(CONTINGENT_TRANSACTION_CONT);
            case 'P' -> Optional.of(PORTFOLIO_TRANSACTION_PORT);
            case '1' -> Optional.of(MARKET_CLOSING_PRICE_CLSE);
            case '2' -> Optional.of(MARKET_CLOSING_PRICE_CLSE_PORTFOLIO_TRANSACTION_PORT);
            case '-' -> Optional.of(NOT_A_REFERENCE_PRICE_TRADE);
            default -> Optional.empty();
        };
    }
}
