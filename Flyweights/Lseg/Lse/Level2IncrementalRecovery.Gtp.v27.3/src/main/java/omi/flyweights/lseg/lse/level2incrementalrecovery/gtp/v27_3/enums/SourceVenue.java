package omi.flyweights.lseg.lse.level2incrementalrecovery.gtp.v27_3.enums;

/**
 * Mandatory field if Request Level = 1. Not considered for other Request Levels.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SourceVenue {

    /**
     * London Stock Exchange
     */
    LONDON_STOCK_EXCHANGE(1);

    private static final SourceVenue[] VALUES = values();

    private final int wire;

    SourceVenue(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SourceVenue get(int wire) {
        for (SourceVenue value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
