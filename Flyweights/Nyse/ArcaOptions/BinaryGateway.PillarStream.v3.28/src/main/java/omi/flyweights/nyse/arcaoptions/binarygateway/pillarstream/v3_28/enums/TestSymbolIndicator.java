package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Indicates whether the symbol is a production or test symbol
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TestSymbolIndicator {

    /**
     * Production symbol
     */
    PRODUCTION((short) 0),

    /**
     * Test symbol
     */
    TEST((short) 1);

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
