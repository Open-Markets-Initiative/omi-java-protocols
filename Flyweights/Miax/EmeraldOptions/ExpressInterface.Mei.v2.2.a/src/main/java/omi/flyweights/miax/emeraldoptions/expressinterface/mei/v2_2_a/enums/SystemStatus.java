package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_a.enums;

/**
 * System Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemStatus {

    /**
     * Firm Interface Start Up Time Ready To Accept Application Messages
     */
    FIRM_INTERFACE_START_UP_TIME_READY_TO_ACCEPT_APPLICATION_MESSAGES('S'),

    /**
     * Lqw Ready To Accept Official Quotes
     */
    LQW_READY_TO_ACCEPT_OFFICIAL_QUOTES('P'),

    /**
     * End Of System Hours
     */
    END_OF_SYSTEM_HOURS('C'),

    /**
     * Pre Lqw Not Ready To Accept Official Quotes
     */
    PRE_LQW_NOT_READY_TO_ACCEPT_OFFICIAL_QUOTES('L'),

    /**
     * System Currently Not Accepting Messages
     */
    SYSTEM_CURRENTLY_NOT_ACCEPTING_MESSAGES('X'),

    /**
     * Start of Test Session (sent before tests).
     */
    START_OF_TEST_SESSION_SENT_BEFORE_TESTS('1'),

    /**
     * End of Test Session.
     */
    END_OF_TEST_SESSION('2');

    private static final SystemStatus[] BY_WIRE = new SystemStatus[256];

    static {
        for (SystemStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SystemStatus(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SystemStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
