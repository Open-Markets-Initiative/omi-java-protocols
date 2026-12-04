package omi.bme.meff.marketandorder.bmegate.v1_6.enums;

import java.util.Optional;

/**
 * Derivative type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ProductType {

    /**
     * Strategy
     */
    STRATEGY('E', "Strategy"),

    /**
     * Future
     */
    FUTURE('F', "Future"),

    /**
     * Option
     */
    OPTION('O', "Option"),

    /**
     * Roll-over
     */
    ROLL_OVER('R', "Roll-over"),

    /**
     * ? Not specified
     */
    NOT_SPECIFIED('?', "? Not specified");

    private final char wire;

    private final String description;

    ProductType(char wire, String description) {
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
    public static Optional<ProductType> fromWire(char wire) {
        return switch (wire) {
            case 'E' -> Optional.of(STRATEGY);
            case 'F' -> Optional.of(FUTURE);
            case 'O' -> Optional.of(OPTION);
            case 'R' -> Optional.of(ROLL_OVER);
            case '?' -> Optional.of(NOT_SPECIFIED);
            default -> Optional.empty();
        };
    }
}
