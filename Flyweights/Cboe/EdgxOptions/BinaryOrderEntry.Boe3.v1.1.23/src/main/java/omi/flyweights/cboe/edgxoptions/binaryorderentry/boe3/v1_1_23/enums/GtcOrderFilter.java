package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Gtc Order Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GtcOrderFilter {

    /**
     * Cancel GTC and GTD orders (default)
     */
    CANCEL_GTC_AND_GTD_ORDERS('C'),

    /**
     * Don't cancel (preserve) GTC and GTD orders
     */
    PRESERVE_GTC_AND_GTD_ORDERS('P');

    private static final GtcOrderFilter[] BY_WIRE = new GtcOrderFilter[256];

    static {
        for (GtcOrderFilter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GtcOrderFilter(char wire) {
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
    public static GtcOrderFilter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
