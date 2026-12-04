package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v2_10_3.enums;

/**
 * Short code for party 2, as qualified by tableSelect2
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ShortCode2 {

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

    private static final ShortCode2[] VALUES = values();

    private final long wire;

    ShortCode2(long wire) {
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
    public static ShortCode2 get(long wire) {
        for (ShortCode2 value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
