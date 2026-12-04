package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * TriggerPriceDirection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerPriceDirection {

    /**
     * Up
     */
    UP('U', "Up"),

    /**
     * Down
     */
    DOWN('D', "Down"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~', "NonRepresentable"),

    /**
     * TriggerPriceDirection
     */
    NO_VALUE('0', "TriggerPriceDirection");

    private final char wire;

    private final String description;

    TriggerPriceDirection(char wire, String description) {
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
    public static Optional<TriggerPriceDirection> fromWire(char wire) {
        return switch (wire) {
            case 'U' -> Optional.of(UP);
            case 'D' -> Optional.of(DOWN);
            case '~' -> Optional.of(NON_REPRESENTABLE);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
