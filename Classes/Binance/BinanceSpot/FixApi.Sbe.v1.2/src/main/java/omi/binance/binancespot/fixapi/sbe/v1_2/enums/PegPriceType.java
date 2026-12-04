package omi.binance.binancespot.fixapi.sbe.v1_2.enums;

import java.util.Optional;

/**
 * PegPriceType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PegPriceType {

    /**
     * MarketPeg
     */
    MARKET_PEG('4', "MarketPeg"),

    /**
     * PrimaryPeg
     */
    PRIMARY_PEG('5', "PrimaryPeg"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable"),

    /**
     * PegPriceType
     */
    NO_VALUE('0', "PegPriceType");

    private final char wire;

    private final String description;

    PegPriceType(char wire, String description) {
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
    public static Optional<PegPriceType> fromWire(char wire) {
        return switch (wire) {
            case '4' -> Optional.of(MARKET_PEG);
            case '5' -> Optional.of(PRIMARY_PEG);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
