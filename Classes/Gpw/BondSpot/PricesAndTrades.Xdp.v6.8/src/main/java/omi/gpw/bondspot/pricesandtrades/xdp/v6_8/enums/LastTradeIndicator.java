package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Last trade at same price indicator
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastTradeIndicator {

    /**
     * Not Last Of A Series Of Trade At The Same Price
     */
    NOT_LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE('0', "Not Last Of A Series Of Trade At The Same Price"),

    /**
     * Last Of A Series Of Trade At The Same Price And
     */
    LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE_AND('1', "Last Of A Series Of Trade At The Same Price And");

    private final char wire;

    private final String description;

    LastTradeIndicator(char wire, String description) {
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
    public static Optional<LastTradeIndicator> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE);
            case '1' -> Optional.of(LAST_OF_A_SERIES_OF_TRADE_AT_THE_SAME_PRICE_AND);
            default -> Optional.empty();
        };
    }
}
