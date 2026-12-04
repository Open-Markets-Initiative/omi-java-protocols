package omi.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

import java.util.Optional;

/**
 * System Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemStatus {

    /**
     * Firm Interface Start Up Time Ready To Accept Application Messages
     */
    FIRM_INTERFACE_START_UP_TIME_READY_TO_ACCEPT_APPLICATION_MESSAGES('S', "Firm Interface Start Up Time Ready To Accept Application Messages"),

    /**
     * Lqw Ready To Accept Official Quotes
     */
    LQW_READY_TO_ACCEPT_OFFICIAL_QUOTES('P', "Lqw Ready To Accept Official Quotes"),

    /**
     * End Of System Hours
     */
    END_OF_SYSTEM_HOURS('C', "End Of System Hours"),

    /**
     * Pre Lqw Not Ready To Accept Official Quotes
     */
    PRE_LQW_NOT_READY_TO_ACCEPT_OFFICIAL_QUOTES('L', "Pre Lqw Not Ready To Accept Official Quotes"),

    /**
     * System Currently Not Accepting Messages
     */
    SYSTEM_CURRENTLY_NOT_ACCEPTING_MESSAGES('X', "System Currently Not Accepting Messages"),

    /**
     * Start of Test Session (sent before tests).
     */
    START_OF_TEST_SESSION_SENT_BEFORE_TESTS('1', "Start of Test Session (sent before tests)."),

    /**
     * End of Test Session.
     */
    END_OF_TEST_SESSION('2', "End of Test Session.");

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
            case 'S' -> Optional.of(FIRM_INTERFACE_START_UP_TIME_READY_TO_ACCEPT_APPLICATION_MESSAGES);
            case 'P' -> Optional.of(LQW_READY_TO_ACCEPT_OFFICIAL_QUOTES);
            case 'C' -> Optional.of(END_OF_SYSTEM_HOURS);
            case 'L' -> Optional.of(PRE_LQW_NOT_READY_TO_ACCEPT_OFFICIAL_QUOTES);
            case 'X' -> Optional.of(SYSTEM_CURRENTLY_NOT_ACCEPTING_MESSAGES);
            case '1' -> Optional.of(START_OF_TEST_SESSION_SENT_BEFORE_TESTS);
            case '2' -> Optional.of(END_OF_TEST_SESSION);
            default -> Optional.empty();
        };
    }
}
