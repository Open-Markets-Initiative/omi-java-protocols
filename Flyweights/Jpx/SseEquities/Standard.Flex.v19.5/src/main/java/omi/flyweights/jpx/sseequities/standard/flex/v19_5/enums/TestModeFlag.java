package omi.flyweights.jpx.sseequities.standard.flex.v19_5.enums;

/**
 * Indicates the flag for identifying the distinction between Production and Test Operation.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TestModeFlag {

    /**
     * Production Operation
     */
    PRODUCTION_OPERATION('1'),

    /**
     * Test Operation
     */
    TEST_OPERATION('2');

    private static final TestModeFlag[] BY_WIRE = new TestModeFlag[256];

    static {
        for (TestModeFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TestModeFlag(char wire) {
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
    public static TestModeFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
