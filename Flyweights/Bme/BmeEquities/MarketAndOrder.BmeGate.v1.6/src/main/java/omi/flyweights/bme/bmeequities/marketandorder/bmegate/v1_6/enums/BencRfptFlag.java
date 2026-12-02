package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Benchmark or Reference Price Indicator MMT
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BencRfptFlag {

    /**
     * Normal Trade
     */
    NORMAL_TRADE(' '),

    /**
     * Benchmark Trade Benc
     */
    BENCHMARK_TRADE_BENC('6'),

    /**
     * Reference Price Trade Rfpt
     */
    REFERENCE_PRICE_TRADE_RFPT('3'),

    /**
     * Contingency Trade Cont
     */
    CONTINGENCY_TRADE_CONT('C'),

    /**
     * Benc Cont
     */
    BENC_CONT('M');

    private static final BencRfptFlag[] BY_WIRE = new BencRfptFlag[256];

    static {
        for (BencRfptFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BencRfptFlag(char wire) {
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
    public static BencRfptFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
