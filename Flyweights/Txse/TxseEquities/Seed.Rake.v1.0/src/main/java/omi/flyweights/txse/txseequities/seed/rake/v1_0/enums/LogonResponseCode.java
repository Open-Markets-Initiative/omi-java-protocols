package omi.flyweights.txse.txseequities.seed.rake.v1_0.enums;

/**
 * Success or failure code from a Logon Request
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum LogonResponseCode {

    /**
     * Logon Success
     */
    SUCCESS((byte) 0),

    /**
     * Incorrect Sender Comp Id
     */
    INCORRECT_SENDER_COMP((byte) 1),

    /**
     * Incorrect Session Id
     */
    INCORRECT_SESSION((byte) 2),

    /**
     * The sequence number requested is larger than the largest known sequence, or is less than 0
     */
    INVALID_NEXT_SEQUENCE((byte) 3),

    /**
     * The RAKE server is configured incorrectly for the login request specified
     */
    INVALID_CONFIGURATION((byte) 4),

    /**
     * Incorrect security token
     */
    INCORRECT_TOKEN((byte) 5);

    private static final LogonResponseCode[] BY_WIRE = new LogonResponseCode[256];

    static {
        for (LogonResponseCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    LogonResponseCode(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LogonResponseCode get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
