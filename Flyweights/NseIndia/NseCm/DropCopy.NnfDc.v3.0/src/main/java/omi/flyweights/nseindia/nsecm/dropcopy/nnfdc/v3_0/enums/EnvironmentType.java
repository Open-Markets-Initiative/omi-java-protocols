package omi.flyweights.nseindia.nsecm.dropcopy.nnfdc.v3_0.enums;

/**
 * Which environment the host is, as a digit
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EnvironmentType {

    /**
     * Production Environment
     */
    PRODUCTION_ENVIRONMENT('1'),

    /**
     * Prod Parallel (Mock) Environment
     */
    PROD_PARALLEL_MOCK_ENVIRONMENT('2'),

    /**
     * Testing Environment
     */
    TESTING_ENVIRONMENT('3');

    private static final EnvironmentType[] BY_WIRE = new EnvironmentType[256];

    static {
        for (EnvironmentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EnvironmentType(char wire) {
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
    public static EnvironmentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
