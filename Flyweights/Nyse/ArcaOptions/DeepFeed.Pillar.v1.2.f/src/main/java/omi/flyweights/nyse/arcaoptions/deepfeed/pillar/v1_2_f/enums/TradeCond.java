package omi.flyweights.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums;

/**
 * Valid values:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond {

    /**
     * outright series order/quote trading electronically with a outright series CUBE Exposed order or outright series CUBE Exposed order trading electronically with outright series
     */
    OUTRIGHT_SERIES_ORDERQUOTE_TRADING_ELECTRONICALLY_WITH_A_OUTRIGHT_SERIES_CUBE_EXPOSED_ORDER_OR_OUTRIGHT_SERIES_CUBE_EXPOSED_ORDER_TRADING_ELECTRONICALLY_WITH_OUTRIGHT_SERIES('a'),

    /**
     * trading of a outright series QCC order
     */
    TRADING_OF_A_OUTRIGHT_SERIES_QCC_ORDER('c'),

    /**
     * outright series floor trade
     */
    OUTRIGHT_SERIES_FLOOR_TRADE('e'),

    /**
     * all outright series electronic trades (excluding away market executions) that were not part of the following transactions: Outright series CUBE, Outright series QCC, Complex order trading electronically with the outright series orders/quotes, ISO trade
     */
    ALL_OUTRIGHT_SERIES_ELECTRONIC_TRADES_EXCLUDING_AWAY_MARKET_EXECUTIONS_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS('I'),

    /**
     * all outright series trades that are generated as part of an Intermarket Sweep order
     */
    ALL_OUTRIGHT_SERIES_TRADES_GENERATED_AS_PART_OF_AN_INTERMARKET_SWEEP_ORDER('S'),

    /**
     * any of the above published after 90 seconds of occurring
     */
    ANY_OF_THE_ABOVE_PUBLISHED_AFTER_90_SECONDS_OF_OCCURRING('D'),

    /**
     * complex order trades that were not part of the following transactions: Complex CUBE, Complex QCC, Complex order trading electronically with the outright series orders/quotes
     */
    COMPLEX_ORDER_TRADES_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS('f'),

    /**
     * complex order trading electronically with a complex CUBE Exposed order or complex CUBE Exposed order trading electronically with Complex CUBE Covered order
     */
    COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_A_COMPLEX_CUBE_EXPOSED_ORDER_OR_COMPLEX_CUBE_EXPOSED_ORDER_TRADING_ELECTRONICALLY_WITH_COMPLEX_CUBE_COVERED_ORDER('g'),

    /**
     * trading of a complex QCC order
     */
    TRADING_OF_A_COMPLEX_QCC_ORDER('h'),

    /**
     * complex order to complex order floor trade
     */
    COMPLEX_ORDER_TO_COMPLEX_ORDER_FLOOR_TRADE('i'),

    /**
     * complex order trading electronically with the outright series orders/quotes
     */
    COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_THE_OUTRIGHT_SERIES_ORDERSQUOTES('j'),

    /**
     * complex order to outright series order floor trade
     */
    COMPLEX_ORDER_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE('m'),

    /**
     * complex order with stock to complex order with stock floor trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_COMPLEX_ORDER_WITH_STOCK_FLOOR_TRADE('p'),

    /**
     * complex order with stock to outright series order floor trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE('s');

    private static final TradeCond[] BY_WIRE = new TradeCond[256];

    static {
        for (TradeCond value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeCond(char wire) {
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
    public static TradeCond get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
