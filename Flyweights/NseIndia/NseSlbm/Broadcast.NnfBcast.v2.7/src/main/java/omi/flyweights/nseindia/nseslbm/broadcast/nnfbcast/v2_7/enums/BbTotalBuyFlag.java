package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

/**
 * Whether there is a buy back order on the buy side
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BbTotalBuyFlag {

    /**
     * No buy back order on the buy side
     */
    NO_BUY_BACK_ORDER((short) 0),

    /**
     * A buy back order on the buy side
     */
    BUY_BACK_ORDER((short) 1);

    private static final BbTotalBuyFlag[] VALUES = values();

    private final short wire;

    BbTotalBuyFlag(short wire) {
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
    public static BbTotalBuyFlag get(short wire) {
        for (BbTotalBuyFlag value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
