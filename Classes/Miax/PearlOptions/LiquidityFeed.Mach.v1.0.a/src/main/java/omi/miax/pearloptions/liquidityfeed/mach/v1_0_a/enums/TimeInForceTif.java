package omi.miax.pearloptions.liquidityfeed.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * Specifies how long the order remains in effect.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForceTif {

    /**
     * Good Till Canceled
     */
    GTC('G', "Good Till Canceled"),

    /**
     * DAY
     */
    DAY('D', "DAY");

    private final char wire;

    private final String description;

    TimeInForceTif(char wire, String description) {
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
    public static Optional<TimeInForceTif> fromWire(char wire) {
        return switch (wire) {
            case 'G' -> Optional.of(GTC);
            case 'D' -> Optional.of(DAY);
            default -> Optional.empty();
        };
    }
}
