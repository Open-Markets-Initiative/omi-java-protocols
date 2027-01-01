package omi.nseindia.nseix.recovery.tbt.v1_4.enums;

import java.util.Optional;

/**
 * Whether the open price or the close price is being determined: 'O' Indicative open price, 'C' Indicative close price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Identifier {

    /**
     * Indicative Open Price
     */
    INDICATIVE_OPEN_PRICE('O', "Indicative Open Price"),

    /**
     * Indicative Close Price
     */
    INDICATIVE_CLOSE_PRICE('C', "Indicative Close Price");

    private final char wire;

    private final String description;

    Identifier(char wire, String description) {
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
    public static Optional<Identifier> fromWire(char wire) {
        return switch (wire) {
            case 'O' -> Optional.of(INDICATIVE_OPEN_PRICE);
            case 'C' -> Optional.of(INDICATIVE_CLOSE_PRICE);
            default -> Optional.empty();
        };
    }
}
