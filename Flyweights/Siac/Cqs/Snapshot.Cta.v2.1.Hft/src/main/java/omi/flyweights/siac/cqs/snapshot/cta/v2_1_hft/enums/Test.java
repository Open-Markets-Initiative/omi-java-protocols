package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Identifies whether the security symbol is a test symbol
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Test {

    /**
     * Not A Test Symbol
     */
    NOT_A_TEST_SYMBOL('0'),

    /**
     * Test Symbol
     */
    TEST_SYMBOL('1');

    private static final Test[] BY_WIRE = new Test[256];

    static {
        for (Test value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Test(char wire) {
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
    public static Test get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
