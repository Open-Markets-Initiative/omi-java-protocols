package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Identifier of the client. Short codes 4 - 4,294,967,295.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ClientId {

    /**
     * None
     */
    NONE(0x0L),

    /**
     * Aggr
     */
    AGGR(0x1L),

    /**
     * Pnal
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
