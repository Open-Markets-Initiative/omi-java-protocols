package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.enums;

/**
 * Short code for party 3, as qualified by tableSelect3
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ShortCode3 {

    /**
     * NONE (no client ID)
     */
    NONE(0x0L),

    /**
     * AGGR (aggregated)
     */
    AGGR(0x1L),

    /**
     * PNAL (pending allocation)
     */
    PNAL(0x2L),

    /**
     * CLIENT (order instructed by client)
     */
    CLIENT(0x3L);

    private static final ShortCode3[] VALUES = values();

    private final long wire;

    ShortCode3(long wire) {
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
    public static ShortCode3 get(long wire) {
        for (ShortCode3 value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
