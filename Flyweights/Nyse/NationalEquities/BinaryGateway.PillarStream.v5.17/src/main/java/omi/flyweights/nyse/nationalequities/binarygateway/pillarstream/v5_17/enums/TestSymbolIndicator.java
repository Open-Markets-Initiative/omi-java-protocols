package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Test Symbol Indicator enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TestSymbolIndicator {

    /**
     * Production Symbol
     */
    PRODUCTION_SYMBOL((short) 0),

    /**
     * Test Symbol
     */
    TEST_SYMBOL((short) 1);

    private static final TestSymbolIndicator[] BY_WIRE = new TestSymbolIndicator[256];

    static {
        for (TestSymbolIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TestSymbolIndicator(short wire) {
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
    public static TestSymbolIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
