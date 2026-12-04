package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The field contains the market of the percentage change of the instrument closing price from the current session in relation to the reference price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarkerPctChangePrice {

    /**
     * Increase
     */
    INCREASE('+', "Increase"),

    /**
     * Decrease
     */
    DECREASE('-', "Decrease"),

    /**
     * No Change
     */
    NO_CHANGE(' ', "No Change");

    private final char wire;

    private final String description;

    MarkerPctChangePrice(char wire, String description) {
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
    public static Optional<MarkerPctChangePrice> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(INCREASE);
            case '-' -> Optional.of(DECREASE);
            case ' ' -> Optional.of(NO_CHANGE);
            default -> Optional.empty();
        };
    }
}
