package omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1.enums;

/**
 * Indicates The Symbol Is A Test Symbol
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TestSymbol {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final TestSymbol[] BY_WIRE = new TestSymbol[256];

    static {
        for (TestSymbol value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TestSymbol(char wire) {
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
    public static TestSymbol get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
