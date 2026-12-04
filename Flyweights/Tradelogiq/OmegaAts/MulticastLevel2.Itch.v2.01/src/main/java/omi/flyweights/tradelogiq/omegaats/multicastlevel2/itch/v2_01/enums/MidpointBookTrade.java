package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.enums;

/**
 * Yes represents Midpoint Book trade on Lynx ATS
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum MidpointBookTrade {

    /**
     * No
     */
    NO(0x0L),

    /**
     * Yes represents Midpoint Book trade on Lynx ATS
     */
    YES(0x1L);

    private static final MidpointBookTrade[] VALUES = values();

    private final long wire;

    MidpointBookTrade(long wire) {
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
    public static MidpointBookTrade get(long wire) {
        for (MidpointBookTrade value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
