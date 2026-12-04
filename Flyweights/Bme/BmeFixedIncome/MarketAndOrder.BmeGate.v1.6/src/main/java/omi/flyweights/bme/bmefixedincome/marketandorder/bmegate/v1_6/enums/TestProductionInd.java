package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums;

/**
 * T: Test P: Production
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TestProductionInd {

    /**
     * T: Test
     */
    TEST('T'),

    /**
     * P: Production
     */
    PRODUCTION('P');

    private static final TestProductionInd[] BY_WIRE = new TestProductionInd[256];

    static {
        for (TestProductionInd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TestProductionInd(char wire) {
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
    public static TestProductionInd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
