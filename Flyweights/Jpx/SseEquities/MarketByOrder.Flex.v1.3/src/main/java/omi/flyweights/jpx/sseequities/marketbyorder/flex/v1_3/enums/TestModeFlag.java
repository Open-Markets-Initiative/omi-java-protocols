package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.enums;

/**
 * Indicates production or test
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TestModeFlag {

    /**
     * Production
     */
    PRODUCTION((short) 1),

    /**
     * Test
     */
    TEST((short) 2);

    private static final TestModeFlag[] BY_WIRE = new TestModeFlag[256];

    static {
        for (TestModeFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TestModeFlag(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TestModeFlag get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
