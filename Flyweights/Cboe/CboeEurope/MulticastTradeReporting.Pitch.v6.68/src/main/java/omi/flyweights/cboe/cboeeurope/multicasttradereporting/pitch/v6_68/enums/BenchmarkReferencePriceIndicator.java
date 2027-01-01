package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

/**
 * MMT Level 3.5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BenchmarkReferencePriceIndicator {

    /**
     * Benc
     */
    BENCHMARK_TRADE('B'),

    /**
     * Rfpt
     */
    REFERENCE_PRICE_TRADE('S'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-'),

    /**
     * Cont
     */
    CONTINGENT_TRADE('C'),

    /**
     * Benc Cont
     */
    BENCHMARK_AND_CONTINGENT_TRADE('M'),

    /**
     * Port Cont
     */
    PORTFOLIO_AND_CONTINGENT_TRADE('N'),

    /**
     * Benc Port Cont
     */
    BENCHMARK_PORTFOLIO_AND_CONTINGENT_TRADE('O'),

    /**
     * Port
     */
    PORTFOLIO_TRADE('P'),

    /**
     * Benc Port
     */
    BENCHMARK_AND_PORTFOLIO_TRADE('Y'),

    /**
     * Clse
     */
    MARKET_CLOSING_PRICE_TRADE('1'),

    /**
     * Clse Port
     */
    MARKET_CLOSING_PRICE_AND_PORTFOLIO_TRADE('2'),

    /**
     * Clse Cont
     */
    MARKET_CLOSING_PRICE_AND_CONTINGENT_TRADE('3'),

    /**
     * Clse Port Cont
     */
    MARKET_CLOSING_PRICE_PORTFOLIO_AND_CONTINGENT_TRADE('4');

    private static final BenchmarkReferencePriceIndicator[] BY_WIRE = new BenchmarkReferencePriceIndicator[256];

    static {
        for (BenchmarkReferencePriceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BenchmarkReferencePriceIndicator(char wire) {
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
    public static BenchmarkReferencePriceIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
