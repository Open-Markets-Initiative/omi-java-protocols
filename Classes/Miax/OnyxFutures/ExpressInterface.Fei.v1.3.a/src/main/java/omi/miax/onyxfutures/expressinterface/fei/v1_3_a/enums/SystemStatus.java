package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * System Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemStatus {

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('S', "Start Of System Hours"),

    /**
     * End Of System Hours
     */
    END_OF_SYSTEM_HOURS('C', "End Of System Hours"),

    /**
     * Start Of Test Session
     */
    START_OF_TEST_SESSION('1', "Start Of Test Session"),

    /**
     * End Of Test Session
     */
    END_OF_TEST_SESSION('2', "End Of Test Session"),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "Downgraded For Older Version");

    private final char wire;

    private final String description;

    SystemStatus(char wire, String description) {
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
    public static Optional<SystemStatus> fromWire(char wire) {
        return switch (wire) {
            case 'S' -> Optional.of(START_OF_SYSTEM_HOURS);
            case 'C' -> Optional.of(END_OF_SYSTEM_HOURS);
            case '1' -> Optional.of(START_OF_TEST_SESSION);
            case '2' -> Optional.of(END_OF_TEST_SESSION);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
