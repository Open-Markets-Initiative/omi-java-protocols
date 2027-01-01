package omi.koscom.mdcsrealtime.commodities.exture.v2_021.enums;

import java.util.Optional;

/**
 * +' : up ' ' : steady '-' : down.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ChangeFromPreviousDaySign {

    /**
     * Up
     */
    UP('+', "Up"),

    /**
     * Steady
     */
    STEADY(' ', "Steady"),

    /**
     * Down
     */
    DOWN('-', "Down");

    private final char wire;

    private final String description;

    ChangeFromPreviousDaySign(char wire, String description) {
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
    public static Optional<ChangeFromPreviousDaySign> fromWire(char wire) {
        return switch (wire) {
            case '+' -> Optional.of(UP);
            case ' ' -> Optional.of(STEADY);
            case '-' -> Optional.of(DOWN);
            default -> Optional.empty();
        };
    }
}
