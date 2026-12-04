package omi.gpw.wse.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Indicates whether the data item "last price" is a valuation price following a valuation trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentValuationPrice {

    /**
     * Not A Valuation Price
     */
    NOT_A_VALUATION_PRICE('0', "Not A Valuation Price"),

    /**
     * Valuation Price
     */
    VALUATION_PRICE('1', "Valuation Price");

    private final char wire;

    private final String description;

    InstrumentValuationPrice(char wire, String description) {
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
    public static Optional<InstrumentValuationPrice> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(NOT_A_VALUATION_PRICE);
            case '1' -> Optional.of(VALUATION_PRICE);
            default -> Optional.empty();
        };
    }
}
