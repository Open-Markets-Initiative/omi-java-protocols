package omi.memx.memxequities.memo.sbe.v1_9.enums;

import java.util.Optional;

/**
 * Defines the time during which an order is eligible for execution.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY((short) 1, "Day"),

    /**
     * ImmediateOrCancel
     */
    IMMEDIATE_OR_CANCEL((short) 2, "ImmediateOrCancel"),

    /**
     * FillOrKill
     */
    FILL_OR_KILL((short) 3, "FillOrKill"),

    /**
     * GoodForTime
     */
    GOOD_FOR_TIME((short) 4, "GoodForTime"),

    /**
     * RegularHoursOnly
     */
    REGULAR_HOURS_ONLY((short) 5, "RegularHoursOnly"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue");

    private final short wire;

    private final String description;

    TimeInForce(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<TimeInForce> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DAY);
            case 2 -> Optional.of(IMMEDIATE_OR_CANCEL);
            case 3 -> Optional.of(FILL_OR_KILL);
            case 4 -> Optional.of(GOOD_FOR_TIME);
            case 5 -> Optional.of(REGULAR_HOURS_ONLY);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
