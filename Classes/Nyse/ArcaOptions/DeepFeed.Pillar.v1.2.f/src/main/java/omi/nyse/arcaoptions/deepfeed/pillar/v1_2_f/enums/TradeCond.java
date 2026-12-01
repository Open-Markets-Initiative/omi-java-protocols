package omi.nyse.arcaoptions.deepfeed.pillar.v1_2_f.enums;

import java.util.Optional;

/**
 * Valid values:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeCond {

    /**
     * outright series order/quote trading electronically with a outright series CUBE Exposed order or outright series CUBE Exposed order trading electronically with outright series
     */
    OUTRIGHT_SERIES_ORDERQUOTE_TRADING_ELECTRONICALLY_WITH_A_OUTRIGHT_SERIES_CUBE_EXPOSED_ORDER_OR_OUTRIGHT_SERIES_CUBE_EXPOSED_ORDER_TRADING_ELECTRONICALLY_WITH_OUTRIGHT_SERIES('a', "outright series order/quote trading electronically with a outright series CUBE Exposed order or outright series CUBE Exposed order trading electronically with outright series"),

    /**
     * trading of a outright series QCC order
     */
    TRADING_OF_A_OUTRIGHT_SERIES_QCC_ORDER('c', "trading of a outright series QCC order"),

    /**
     * outright series floor trade
     */
    OUTRIGHT_SERIES_FLOOR_TRADE('e', "outright series floor trade"),

    /**
     * all outright series electronic trades (excluding away market executions) that were not part of the following transactions: Outright series CUBE, Outright series QCC, Complex order trading electronically with the outright series orders/quotes, ISO trade
     */
    ALL_OUTRIGHT_SERIES_ELECTRONIC_TRADES_EXCLUDING_AWAY_MARKET_EXECUTIONS_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS('I', "all outright series electronic trades (excluding away market executions) that were not part of the following transactions: Outright series CUBE, Outright series QCC, Complex order trading electronically with the outright series orders/quotes, ISO trade"),

    /**
     * all outright series trades that are generated as part of an Intermarket Sweep order
     */
    ALL_OUTRIGHT_SERIES_TRADES_GENERATED_AS_PART_OF_AN_INTERMARKET_SWEEP_ORDER('S', "all outright series trades that are generated as part of an Intermarket Sweep order"),

    /**
     * any of the above published after 90 seconds of occurring
     */
    ANY_OF_THE_ABOVE_PUBLISHED_AFTER_90_SECONDS_OF_OCCURRING('D', "any of the above published after 90 seconds of occurring"),

    /**
     * complex order trades that were not part of the following transactions: Complex CUBE, Complex QCC, Complex order trading electronically with the outright series orders/quotes
     */
    COMPLEX_ORDER_TRADES_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS('f', "complex order trades that were not part of the following transactions: Complex CUBE, Complex QCC, Complex order trading electronically with the outright series orders/quotes"),

    /**
     * complex order trading electronically with a complex CUBE Exposed order or complex CUBE Exposed order trading electronically with Complex CUBE Covered order
     */
    COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_A_COMPLEX_CUBE_EXPOSED_ORDER_OR_COMPLEX_CUBE_EXPOSED_ORDER_TRADING_ELECTRONICALLY_WITH_COMPLEX_CUBE_COVERED_ORDER('g', "complex order trading electronically with a complex CUBE Exposed order or complex CUBE Exposed order trading electronically with Complex CUBE Covered order"),

    /**
     * trading of a complex QCC order
     */
    TRADING_OF_A_COMPLEX_QCC_ORDER('h', "trading of a complex QCC order"),

    /**
     * complex order to complex order floor trade
     */
    COMPLEX_ORDER_TO_COMPLEX_ORDER_FLOOR_TRADE('i', "complex order to complex order floor trade"),

    /**
     * complex order trading electronically with the outright series orders/quotes
     */
    COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_THE_OUTRIGHT_SERIES_ORDERSQUOTES('j', "complex order trading electronically with the outright series orders/quotes"),

    /**
     * complex order to outright series order floor trade
     */
    COMPLEX_ORDER_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE('m', "complex order to outright series order floor trade"),

    /**
     * complex order with stock to complex order with stock floor trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_COMPLEX_ORDER_WITH_STOCK_FLOOR_TRADE('p', "complex order with stock to complex order with stock floor trade"),

    /**
     * complex order with stock to outright series order floor trade
     */
    COMPLEX_ORDER_WITH_STOCK_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE('s', "complex order with stock to outright series order floor trade");

    private final char wire;

    private final String description;

    TradeCond(char wire, String description) {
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
    public static Optional<TradeCond> fromWire(char wire) {
        return switch (wire) {
            case 'a' -> Optional.of(OUTRIGHT_SERIES_ORDERQUOTE_TRADING_ELECTRONICALLY_WITH_A_OUTRIGHT_SERIES_CUBE_EXPOSED_ORDER_OR_OUTRIGHT_SERIES_CUBE_EXPOSED_ORDER_TRADING_ELECTRONICALLY_WITH_OUTRIGHT_SERIES);
            case 'c' -> Optional.of(TRADING_OF_A_OUTRIGHT_SERIES_QCC_ORDER);
            case 'e' -> Optional.of(OUTRIGHT_SERIES_FLOOR_TRADE);
            case 'I' -> Optional.of(ALL_OUTRIGHT_SERIES_ELECTRONIC_TRADES_EXCLUDING_AWAY_MARKET_EXECUTIONS_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS);
            case 'S' -> Optional.of(ALL_OUTRIGHT_SERIES_TRADES_GENERATED_AS_PART_OF_AN_INTERMARKET_SWEEP_ORDER);
            case 'D' -> Optional.of(ANY_OF_THE_ABOVE_PUBLISHED_AFTER_90_SECONDS_OF_OCCURRING);
            case 'f' -> Optional.of(COMPLEX_ORDER_TRADES_THAT_WERE_NOT_PART_OF_CERTAIN_TRANSACTIONS);
            case 'g' -> Optional.of(COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_A_COMPLEX_CUBE_EXPOSED_ORDER_OR_COMPLEX_CUBE_EXPOSED_ORDER_TRADING_ELECTRONICALLY_WITH_COMPLEX_CUBE_COVERED_ORDER);
            case 'h' -> Optional.of(TRADING_OF_A_COMPLEX_QCC_ORDER);
            case 'i' -> Optional.of(COMPLEX_ORDER_TO_COMPLEX_ORDER_FLOOR_TRADE);
            case 'j' -> Optional.of(COMPLEX_ORDER_TRADING_ELECTRONICALLY_WITH_THE_OUTRIGHT_SERIES_ORDERSQUOTES);
            case 'm' -> Optional.of(COMPLEX_ORDER_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE);
            case 'p' -> Optional.of(COMPLEX_ORDER_WITH_STOCK_TO_COMPLEX_ORDER_WITH_STOCK_FLOOR_TRADE);
            case 's' -> Optional.of(COMPLEX_ORDER_WITH_STOCK_TO_OUTRIGHT_SERIES_ORDER_FLOOR_TRADE);
            default -> Optional.empty();
        };
    }
}
