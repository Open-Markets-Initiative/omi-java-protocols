package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums;

/**
 * Session-level permission controlling eligible symbol types.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SymbolEligibility {

    /**
     * All Symbols (Production and Test Symbols)
     */
    ALL_SYMBOLS((short) 1),

    /**
     * Test Symbols only
     */
    TEST_SYMBOLS_ONLY((short) 2);

    private static final SymbolEligibility[] BY_WIRE = new SymbolEligibility[256];

    static {
        for (SymbolEligibility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SymbolEligibility(short wire) {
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
    public static SymbolEligibility get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
