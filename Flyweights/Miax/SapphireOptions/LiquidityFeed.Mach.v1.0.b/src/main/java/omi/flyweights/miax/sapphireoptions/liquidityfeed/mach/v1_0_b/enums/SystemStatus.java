package omi.flyweights.miax.sapphireoptions.liquidityfeed.mach.v1_0_b.enums;

/**
 * Current system status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SystemStatus {

    /**
     * Start of System hours
     */
    START_OF_SYSTEM_HOURS('S'),

    /**
     * End of System hours
     */
    END_OF_SYSTEM_HOURS('C'),

    /**
     * Start of Test Session (sent before tests).
     */
    START_OF_TEST_SESSION('1'),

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
