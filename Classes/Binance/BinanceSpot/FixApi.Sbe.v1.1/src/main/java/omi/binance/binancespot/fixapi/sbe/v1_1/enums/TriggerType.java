package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * TriggerType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerType {

    /**
     * PriceMovement
     */
    PRICE_MOVEMENT('4', "PriceMovement"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable"),

    /**
     * TriggerType
     */
    NO_VALUE('0', "TriggerType");

    private final char wire;

    private final String description;

    TriggerType(char wire, String description) {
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
    public static Optional<TriggerType> fromWire(char wire) {
        return switch (wire) {
            case '4' -> Optional.of(PRICE_MOVEMENT);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
