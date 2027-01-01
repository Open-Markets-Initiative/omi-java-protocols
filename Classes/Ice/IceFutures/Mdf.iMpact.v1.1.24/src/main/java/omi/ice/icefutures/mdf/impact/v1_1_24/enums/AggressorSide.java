package omi.ice.icefutures.mdf.impact.v1_1_24.enums;

import java.util.Optional;

/**
 * ‘ ‘ – No Aggressor
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AggressorSide {

    /**
     * No Aggressor
     */
    NO_AGGRESSOR(' ', "No Aggressor"),

    /**
     * Buy
     */
    BUY('1', "Buy"),

    /**
     * Sell
     */
    SELL('2', "Sell");

    private final char wire;

    private final String description;

    AggressorSide(char wire, String description) {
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
    public static Optional<AggressorSide> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NO_AGGRESSOR);
            case '1' -> Optional.of(BUY);
            case '2' -> Optional.of(SELL);
            default -> Optional.empty();
        };
    }
}
