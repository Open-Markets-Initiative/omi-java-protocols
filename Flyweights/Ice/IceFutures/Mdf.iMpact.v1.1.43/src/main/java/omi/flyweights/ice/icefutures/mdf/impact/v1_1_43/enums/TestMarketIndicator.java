package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums;

/**
 * Indicates Test Market. ‘Y’ or ‘N’
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TestMarketIndicator {

    /**
     * Test Market
     */
    YES('Y'),

    /**
     * Non Test Market
     */
    NO('N');

    private static final TestMarketIndicator[] BY_WIRE = new TestMarketIndicator[256];

    static {
        for (TestMarketIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TestMarketIndicator(char wire) {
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
    public static TestMarketIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
