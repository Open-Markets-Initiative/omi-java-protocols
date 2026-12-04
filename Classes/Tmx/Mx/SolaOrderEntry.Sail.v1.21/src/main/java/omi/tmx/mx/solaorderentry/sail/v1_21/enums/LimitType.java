package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Type of limit: 1 = Net Exposure 2 = Long Exposure 3 = Short Exposure 4 = Net Position 5 = Long Position 6 = Short Position
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LimitType {

    /**
     * Net Exposure
     */
    NET_EXPOSURE('1', "Net Exposure"),

    /**
     * Long Exposure
     */
    LONG_EXPOSURE('2', "Long Exposure"),

    /**
     * Short Exposure
     */
    SHORT_EXPOSURE('3', "Short Exposure"),

    /**
     * Net Position
     */
    NET_POSITION('4', "Net Position"),

    /**
     * Long Position
     */
    LONG_POSITION('5', "Long Position"),

    /**
     * Short Position
     */
    SHORT_POSITION('6', "Short Position");

    private final char wire;

    private final String description;

    LimitType(char wire, String description) {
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
    public static Optional<LimitType> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NET_EXPOSURE);
            case '2' -> Optional.of(LONG_EXPOSURE);
            case '3' -> Optional.of(SHORT_EXPOSURE);
            case '4' -> Optional.of(NET_POSITION);
            case '5' -> Optional.of(LONG_POSITION);
            case '6' -> Optional.of(SHORT_POSITION);
            default -> Optional.empty();
        };
    }
}
