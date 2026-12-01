package omi.omi.sbe.example.sbe.v2.enums;

import java.util.Optional;

/**
 * TradingDayEvent
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingDayEvent {

    /**
     * A trading day starts: its date is the day in force from here.
     */
    START((short) 1, "A trading day starts: its date is the day in force from here."),

    /**
     * The trading day ends: its date is the day that ended.
     */
    END((short) 2, "The trading day ends: its date is the day that ended."),

    /**
     * A test session starts (no trading day): its date is the day in force.
     */
    TEST_START((short) 3, "A test session starts (no trading day): its date is the day in force."),

    /**
     * A test session ends: its date is the day in force.
     */
    TEST_END((short) 4, "A test session ends: its date is the day in force."),

    /**
     * Not set.
     */
    UNSET((short) 255, "Not set.");

    private final short wire;

    private final String description;

    TradingDayEvent(short wire, String description) {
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
    public static Optional<TradingDayEvent> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(START);
            case 2 -> Optional.of(END);
            case 3 -> Optional.of(TEST_START);
            case 4 -> Optional.of(TEST_END);
            case 255 -> Optional.of(UNSET);
            default -> Optional.empty();
        };
    }
}
