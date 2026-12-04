package omi.qse.qsecash.marketdata.xdp.v2_6.enums;

import java.util.Optional;

/**
 * Sequencing related conditions, Last of a series of trades at the same price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradCond2 {

    /**
     * Not Last Of A Series Of Trades At The Same Price
     */
    NOT_LAST_OF_A_SERIES_OF_TRADES_AT_THE_SAME_PRICE('0', "Not Last Of A Series Of Trades At The Same Price"),

    /**
     * Last Of A Series Of Trade At The Same Price
     */
    LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE('1', "Last Of A Series Of Trade At The Same Price");

    private final char wire;

    private final String description;

    TradCond2(char wire, String description) {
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
    public static Optional<TradCond2> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_LAST_OF_A_SERIES_OF_TRADES_AT_THE_SAME_PRICE);
            case '1' -> Optional.of(LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE);
            default -> Optional.empty();
        };
    }
}
