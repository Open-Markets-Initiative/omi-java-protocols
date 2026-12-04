package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.enums;

import java.util.Optional;

/**
 * O=Price is the Opening price C=Price is the Closing price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OpenCloseIndicator {

    /**
     * Price is the Opening price
     */
    OPENING_PRICE('O', "Price is the Opening price"),

    /**
     * Price is the Closing price
     */
    CLOSING_PRICE('C', "Price is the Closing price");

    private final char wire;

    private final String description;

    OpenCloseIndicator(char wire, String description) {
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
    public static Optional<OpenCloseIndicator> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(OPENING_PRICE);
            case 'C' -> Optional.of(CLOSING_PRICE);
            default -> Optional.empty();
        };
    }
}
