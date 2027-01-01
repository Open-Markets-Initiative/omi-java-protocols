package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * Defines the ExecutorId values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutorId {

    /**
     * NORE (Timing and location of the execution determined by the client of the Participant)
     */
    NORE(0x3L);

    private static final ExecutorId[] VALUES = values();

    private final long wire;

    ExecutorId(long wire) {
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
    public static ExecutorId get(long wire) {
        for (ExecutorId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
