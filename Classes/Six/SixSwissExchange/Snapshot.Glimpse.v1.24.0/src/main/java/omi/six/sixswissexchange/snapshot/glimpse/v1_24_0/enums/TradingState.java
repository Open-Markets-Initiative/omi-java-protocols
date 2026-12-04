package omi.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums;

import java.util.Optional;

/**
 * Current trading state for Orderbook
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingState {

    /**
     * Trading
     */
    TRADING('T', "Trading"),

    /**
     * Suspended
     */
    SUSPENDED('V', "Suspended"),

    /**
     * SwissAtMid order book suspended
     */
    SWISS_AT_MID_ORDER_BOOK_SUSPENDED('M', "SwissAtMid order book suspended"),

    /**
     * Swiss EBBO order book suspended
     */
    SWISS_EBBO_ORDER_BOOK_SUSPENDED('E', "Swiss EBBO order book suspended"),

    /**
     * Swiss EBBO and SwissAtMid order books suspended
     */
    SWISS_EBBO_AND_SWISS_AT_MID_ORDER_BOOKS_SUSPENDED('O', "Swiss EBBO and SwissAtMid order books suspended"),

    /**
     * Underlying condition
     */
    UNDERLYING_CONDITION('U', "Underlying condition"),

    /**
     * Quote on Demand (QOD) order book suspended
     */
    QUOTE_ON_DEMAND_ORDER_BOOK_SUSPENDED('Q', "Quote on Demand (QOD) order book suspended"),

    /**
     * CLOB suspended and QOD order book in trading
     */
    CLOB_SUSPENDED_AND_QOD_ORDER_BOOK_IN_TRADING('C', "CLOB suspended and QOD order book in trading"),

    /**
     * "LP Bid only" active
     */
    LP_BID_ONLY_ACTIVE('L', "\"LP Bid only\" active"),

    /**
     * "LP Bid only" active and QOD order book suspended
     */
    LP_BID_ONLY_ACTIVE_AND_QOD_ORDER_BOOK_SUSPENDED('P', "\"LP Bid only\" active and QOD order book suspended");

    private final char wire;

    private final String description;

    TradingState(char wire, String description) {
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
    public static Optional<TradingState> fromWire(char wire) {
        return switch (wire) {
            case 'T' -> Optional.of(TRADING);
            case 'V' -> Optional.of(SUSPENDED);
            case 'M' -> Optional.of(SWISS_AT_MID_ORDER_BOOK_SUSPENDED);
            case 'E' -> Optional.of(SWISS_EBBO_ORDER_BOOK_SUSPENDED);
            case 'O' -> Optional.of(SWISS_EBBO_AND_SWISS_AT_MID_ORDER_BOOKS_SUSPENDED);
            case 'U' -> Optional.of(UNDERLYING_CONDITION);
            case 'Q' -> Optional.of(QUOTE_ON_DEMAND_ORDER_BOOK_SUSPENDED);
            case 'C' -> Optional.of(CLOB_SUSPENDED_AND_QOD_ORDER_BOOK_IN_TRADING);
            case 'L' -> Optional.of(LP_BID_ONLY_ACTIVE);
            case 'P' -> Optional.of(LP_BID_ONLY_ACTIVE_AND_QOD_ORDER_BOOK_SUSPENDED);
            default -> Optional.empty();
        };
    }
}
