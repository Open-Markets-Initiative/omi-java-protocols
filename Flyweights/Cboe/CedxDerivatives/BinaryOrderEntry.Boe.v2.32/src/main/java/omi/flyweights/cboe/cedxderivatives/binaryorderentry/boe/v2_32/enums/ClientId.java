package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_32.enums;

/**
 * Defines the ClientId values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ClientId {

    /**
     * NONE (No Client for this order)
     */
    NONE(0x0L),

    /**
     * AGGR (An aggregation of multiple client orders)
     */
    AGGR(0x1L),

    /**
     * PNAL (Clients are pending allocation)
     */
    PNAL(0x2L);

    private static final ClientId[] VALUES = values();

    private final long wire;

    ClientId(long wire) {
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
    public static ClientId get(long wire) {
        for (ClientId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
