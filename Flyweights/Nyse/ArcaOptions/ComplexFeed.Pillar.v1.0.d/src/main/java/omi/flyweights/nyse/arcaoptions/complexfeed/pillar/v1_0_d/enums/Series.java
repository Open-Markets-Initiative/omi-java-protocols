package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.enums;

/**
 * Settlement related conditions. Valid values:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Series {

    /**
     * outright series order/quote trading electronically with a outright series CUBE Exposed order or outright series CUBE Exposed order trading electronically with outright series
     */
    CUBE('a'),

    /**
     * trading of a outright series QCC order
     */
    OCC('c'),

    /**
     * outright series floor trade
     */
    FLOOR_TRADE('e'),

    /**
     * Other outright series
     */
    OTHER_OUTRIGHT_SERIES('I'),

    /**
     * all outright series trades that are generated as part of an Intermarket Sweep order
     */
    ISO_SWEEP('S'),

    /**
     * any of the above published after 90 seconds of occurring
     */
    AFTER_90_SECONDS('D'),

    /**
     * complex order trades that were not part of the following transactions
     */
    OTHER_COMPLEX_ORDERS('f'),

    /**
     * complex order trading electronically with a complex CUBE Exposed order or complex CUBE Exposed order trading electronically with Complex CUBE Covered order
     */
    COMPLEX_CUBE('g'),

    /**
     * trading of a complex QCC order
     */
    COMPLEX_QCC_ORDER('H'),

    /**
     * Complex order to complex order floor trade
     */
    COMPLEX_FLOOR_ORDER('i'),

    /**
     * complex order trading electronically with the outright series orders/quotes
     */
    COMPLEX_ORDER_TRADING_WITH_THE_OUTRIGHT_SERIES('j'),

    /**
     * Complex Order To Outright Series Orderfloor Trade
     */
    COMPLEX_ORDER_TO_OUTRIGHT_SERIES_ORDERFLOOR_TRADE('m'),

    /**
     * Complex Order With Stock To Complex Order With Stock Floor Trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_COMPLEX_ORDER_WITH_STOCK_FLOOR_TRADE('p'),

    /**
     * Complex Order With Stock To Outright Series Order Floor Trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE('s');

    private static final Series[] BY_WIRE = new Series[256];

    static {
        for (Series value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Series(char wire) {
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
    public static Series get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
