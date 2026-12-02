package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * testMarketIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TestMarketIndicator {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1);

    private static final TestMarketIndicator[] BY_WIRE = new TestMarketIndicator[256];

    static {
        for (TestMarketIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TestMarketIndicator(short wire) {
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
    public static TestMarketIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
