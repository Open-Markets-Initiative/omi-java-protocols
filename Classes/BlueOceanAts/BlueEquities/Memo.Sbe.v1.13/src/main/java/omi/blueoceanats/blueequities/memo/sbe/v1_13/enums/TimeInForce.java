package omi.blueoceanats.blueequities.memo.sbe.v1_13.enums;

import java.util.Optional;

/**
 * Defines the time during which an order is eligible for execution
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY('0', "Day"),

    /**
     * ImmediateOrCancel
     */
    IMMEDIATE_OR_CANCEL('3', "ImmediateOrCancel"),

    /**
     * FillOrKill
     */
    FILL_OR_KILL('4', "FillOrKill"),

    /**
     * GoodForTime
     */
    GOOD_FOR_TIME('A', "GoodForTime"),

    /**
     * RegularHoursOnly
     */
    REGULAR_HOURS_ONLY('F', "RegularHoursOnly");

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
            case '3' -> Optional.of(IMMEDIATE_OR_CANCEL);
            case '4' -> Optional.of(FILL_OR_KILL);
            case 'A' -> Optional.of(GOOD_FOR_TIME);
            case 'F' -> Optional.of(REGULAR_HOURS_ONLY);
            default -> Optional.empty();
        };
    }
}
