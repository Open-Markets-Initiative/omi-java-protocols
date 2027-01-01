package omi.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

import java.util.Optional;

/**
 * MMT Level 3.5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BenchmarkReferencePriceIndicator {

    /**
     * Benc
     */
    BENCHMARK_TRADE('B', "Benc"),

    /**
     * Rfpt
     */
    REFERENCE_PRICE_TRADE('S', "Rfpt"),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-', "Not Specified"),

    /**
     * Cont
     */
    CONTINGENT_TRADE('C', "Cont"),

    /**
     * Benc Cont
     */
    BENCHMARK_AND_CONTINGENT_TRADE('M', "Benc Cont"),

    /**
     * Port Cont
     */
    PORTFOLIO_AND_CONTINGENT_TRADE('N', "Port Cont"),

    /**
     * Benc Port Cont
     */
    BENCHMARK_PORTFOLIO_AND_CONTINGENT_TRADE('O', "Benc Port Cont"),

    /**
     * Port
     */
    PORTFOLIO_TRADE('P', "Port"),

    /**
     * Benc Port
     */
    BENCHMARK_AND_PORTFOLIO_TRADE('Y', "Benc Port"),

    /**
     * Clse
     */
    MARKET_CLOSING_PRICE_TRADE('1', "Clse"),

    /**
     * Clse Port
     */
    MARKET_CLOSING_PRICE_AND_PORTFOLIO_TRADE('2', "Clse Port"),

    /**
     * Clse Cont
     */
    MARKET_CLOSING_PRICE_AND_CONTINGENT_TRADE('3', "Clse Cont"),

    /**
     * Clse Port Cont
     */
    MARKET_CLOSING_PRICE_PORTFOLIO_AND_CONTINGENT_TRADE('4', "Clse Port Cont");

    private final char wire;

    private final String description;

    BenchmarkReferencePriceIndicator(char wire, String description) {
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
    public static Optional<BenchmarkReferencePriceIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BENCHMARK_TRADE);
            case 'S' -> Optional.of(REFERENCE_PRICE_TRADE);
            case '-' -> Optional.of(NOT_SPECIFIED);
            case 'C' -> Optional.of(CONTINGENT_TRADE);
            case 'M' -> Optional.of(BENCHMARK_AND_CONTINGENT_TRADE);
            case 'N' -> Optional.of(PORTFOLIO_AND_CONTINGENT_TRADE);
            case 'O' -> Optional.of(BENCHMARK_PORTFOLIO_AND_CONTINGENT_TRADE);
            case 'P' -> Optional.of(PORTFOLIO_TRADE);
            case 'Y' -> Optional.of(BENCHMARK_AND_PORTFOLIO_TRADE);
            case '1' -> Optional.of(MARKET_CLOSING_PRICE_TRADE);
            case '2' -> Optional.of(MARKET_CLOSING_PRICE_AND_PORTFOLIO_TRADE);
            case '3' -> Optional.of(MARKET_CLOSING_PRICE_AND_CONTINGENT_TRADE);
            case '4' -> Optional.of(MARKET_CLOSING_PRICE_PORTFOLIO_AND_CONTINGENT_TRADE);
            default -> Optional.empty();
        };
    }
}
