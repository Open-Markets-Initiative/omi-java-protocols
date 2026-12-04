package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Time in Force
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Immediate or Cancel
     */
    IOC('I', "Immediate or Cancel"),

    /**
     * Day
     */
    DAY('D', "Day"),

    /**
     * Fill or Kill
     */
    FOK('F', "Fill or Kill"),

    /**
     * Good ‘til Cancel
     */
    GTC('C', "Good \u2018til Cancel"),

    /**
     * Good ‘til Date
     */
    GTD('X', "Good \u2018til Date");

    private final char wire;

    private final String description;

    TimeInForce(char wire, String description) {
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
    public static Optional<TimeInForce> fromWire(char wire) {
        return switch (wire) {
            case 'I' -> Optional.of(IOC);
            case 'D' -> Optional.of(DAY);
            case 'F' -> Optional.of(FOK);
            case 'C' -> Optional.of(GTC);
            case 'X' -> Optional.of(GTD);
            default -> Optional.empty();
        };
    }
}
