package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums;

import java.util.Optional;

/**
 * 1: Start of Allocation 2: End of Allocation.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StartEndOfAllocation {

    /**
     * Start Of Allocation
     */
    START_OF_ALLOCATION('1', "Start Of Allocation"),

    /**
     * End Of Allocation
     */
    END_OF_ALLOCATION('2', "End Of Allocation");

    private final char wire;

    private final String description;

    StartEndOfAllocation(char wire, String description) {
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
    public static Optional<StartEndOfAllocation> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(START_OF_ALLOCATION);
            case '2' -> Optional.of(END_OF_ALLOCATION);
            default -> Optional.empty();
        };
    }
}
