package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Latest auction market status available at the workstation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionMarketStatus {

    /**
     * PreOpen, only for the normal market
     */
    PREOPEN((short) 0),

    /**
     * Open
     */
    OPEN((short) 1),

    /**
     * Closed
     */
    CLOSED((short) 2),

    /**
     * Preopen ended; chapter 3 describes this value as Suspended
     */
    PREOPEN_ENDED((short) 3);

    private static final AuctionMarketStatus[] VALUES = values();

    private final short wire;

    AuctionMarketStatus(short wire) {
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
    public static AuctionMarketStatus get(short wire) {
        for (AuctionMarketStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
