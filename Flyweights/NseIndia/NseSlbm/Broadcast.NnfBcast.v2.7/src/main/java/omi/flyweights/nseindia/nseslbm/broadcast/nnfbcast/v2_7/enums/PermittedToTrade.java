package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Whether the security is permitted to trade
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PermittedToTrade {

    /**
     * Listed but not permitted to trade
     */
    LISTED_NOT_PERMITTED((short) 0),

    /**
     * Permitted to trade
     */
    PERMITTED((short) 1);

    private static final PermittedToTrade[] VALUES = values();

    private final short wire;

    PermittedToTrade(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PermittedToTrade get(short wire) {
        for (PermittedToTrade value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
