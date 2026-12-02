package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums;

/**
 * Venue from which market data is received for the instrument.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SourceVenue {

    /**
     * Trad Echo
     */
    TRAD_ECHO(11);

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
