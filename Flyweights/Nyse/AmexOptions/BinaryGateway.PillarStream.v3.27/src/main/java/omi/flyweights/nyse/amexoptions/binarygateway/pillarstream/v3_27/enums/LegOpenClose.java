package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * Per-leg open or close indicators for complex orders only
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum LegOpenClose {

    /**
     * Open
     */
    OPEN(0x0L),

    /**
     * Close
     */
    CLOSE(0x1L);

    private static final LegOpenClose[] VALUES = values();

    private final long wire;

    LegOpenClose(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static LegOpenClose get(long wire) {
        for (LegOpenClose value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
