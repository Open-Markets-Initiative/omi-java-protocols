package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

/**
 * MMT Level 3.5
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BenchmarkReferencePriceIndicator {

    /**
     * Benchmark Trade If Optionally Set By Reporting Party
     */
    BENCHMARK_TRADE_IF_OPTIONALLY_SET_BY_REPORTING_PARTY('B'),

    /**
     * Reference Price Trade
     */
    REFERENCE_PRICE_TRADE('S'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-'),

    /**
     * Cont
     */
    CONT('C'),

    /**
     * Benc Cont
     */
    BENC_CONT('M'),

    /**
     * Port Cont
     */
    PORT_CONT('N'),

    /**
     * Benc Port Cont
     */
    BENC_PORT_CONT('O'),

    /**
     * Port
     */
    PORT('P'),

    /**
     * Benc Port
     */
    BENC_PORT('Y'),

    /**
     * Clse
     */
    CLSE('1'),

    /**
     * Clse Port
     */
    CLSE_PORT('2'),

    /**
     * Clse Cont
     */
    CLSE_CONT('3'),

    /**
     * Clse Port Cont
     */
    CLSE_PORT_CONT('4');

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
