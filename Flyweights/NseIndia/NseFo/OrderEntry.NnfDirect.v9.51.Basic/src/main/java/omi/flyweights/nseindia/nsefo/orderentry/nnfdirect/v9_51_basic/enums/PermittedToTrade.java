package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.enums;

/**
 * Whether the security may be traded
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PermittedToTrade {

    /**
     * Listed But Not Permitted To Trade
     */
    LISTED_BUT_NOT_PERMITTED_TO_TRADE((short) 0),

    /**
     * Permitted To Trade
     */
    PERMITTED_TO_TRADE((short) 1),

    /**
     * Trading allowed only in case of outage at Bse
     */
    BSE_LISTED((short) 2);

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
