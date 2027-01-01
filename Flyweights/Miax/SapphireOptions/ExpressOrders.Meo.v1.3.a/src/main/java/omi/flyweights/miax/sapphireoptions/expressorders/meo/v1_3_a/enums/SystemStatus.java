package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

/**
 * Current system status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemStatus {

    /**
     * Start Of System Hours
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * End Of System Hours
     */
    END_OF_SYSTEM_HOURS('C'),

    /**
     * Ready to accept Orders
     */
    LOW('P'),

    /**
     * Not Ready to accept application messages including Orders
     */
    NOT_IN_LOW('L'),

    /**
     * Mpid Product Assignment Window Open
     */
    MPID_PRODUCT_ASSIGNMENT_WINDOW_OPEN('M'),

    /**
     * Mpid Product Assignment Window Closed
     */
    MPID_PRODUCT_ASSIGNMENT_WINDOW_CLOSED('E'),

    /**
     * Sent before tests
     */
    START_OF_TEST_SESSION('1'),

    /**
     * End Of Test Session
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
