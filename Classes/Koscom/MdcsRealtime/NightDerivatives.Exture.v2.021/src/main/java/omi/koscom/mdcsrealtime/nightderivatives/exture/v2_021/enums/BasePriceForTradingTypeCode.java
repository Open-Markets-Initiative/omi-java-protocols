package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 0: N/A 1: Regular Price 2: Price change with no trade 3: theoretical price 4: closing price of underlying asset.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BasePriceForTradingTypeCode {

    /**
     * N/A
     */
    NOT_APPLICABLE('0', "N/A"),

    /**
     * Regular Price
     */
    REGULAR_PRICE('1', "Regular Price"),

    /**
     * Price Change With No Trade
     */
    PRICE_CHANGE_WITH_NO_TRADE('2', "Price Change With No Trade"),

    /**
     * Theoretical Price
     */
    THEORETICAL_PRICE('3', "Theoretical Price"),

    /**
     * Closing Price Of Underlying Asset
     */
    CLOSING_PRICE_OF_UNDERLYING_ASSET('4', "Closing Price Of Underlying Asset");

    private final char wire;

    private final String description;

    BasePriceForTradingTypeCode(char wire, String description) {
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
    public static Optional<BasePriceForTradingTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_APPLICABLE);
            case '1' -> Optional.of(REGULAR_PRICE);
            case '2' -> Optional.of(PRICE_CHANGE_WITH_NO_TRADE);
            case '3' -> Optional.of(THEORETICAL_PRICE);
            case '4' -> Optional.of(CLOSING_PRICE_OF_UNDERLYING_ASSET);
            default -> Optional.empty();
        };
    }
}
