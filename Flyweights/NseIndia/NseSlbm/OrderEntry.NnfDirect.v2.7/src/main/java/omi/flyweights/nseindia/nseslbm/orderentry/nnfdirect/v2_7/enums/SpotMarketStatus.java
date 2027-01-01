package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Latest spot market status available at the workstation
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SpotMarketStatus {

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

    private static final SpotMarketStatus[] VALUES = values();

    private final short wire;

    SpotMarketStatus(short wire) {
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
    public static SpotMarketStatus get(short wire) {
        for (SpotMarketStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
