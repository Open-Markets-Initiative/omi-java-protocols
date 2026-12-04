package omi.bme.meff.marketandorder.bmegate.v1_6.enums;

import java.util.Optional;

/**
 * GTD orders are not supported
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day (0)
     */
    DAY('0', "Day (0)"),

    /**
     * At Opening (2)
     */
    AT_OPENING('2', "At Opening (2)"),

    /**
     * IOC (3)
     */
    IMMEDIATE_OR_CANCEL('3', "IOC (3)"),

    /**
     * FOK (4)
     */
    FILL_OR_KILL('4', "FOK (4)");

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
            case '0' -> Optional.of(DAY);
            case '2' -> Optional.of(AT_OPENING);
            case '3' -> Optional.of(IMMEDIATE_OR_CANCEL);
            case '4' -> Optional.of(FILL_OR_KILL);
            default -> Optional.empty();
        };
    }
}
