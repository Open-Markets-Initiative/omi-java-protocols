package omi.flyweights.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums;

/**
 * Trading status of the security.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * Preopen
     */
    PREOPEN((short) 1),

    /**
     * Open
     */
    OPEN((short) 2),

    /**
     * Suspended
     */
    SUSPENDED((short) 3),

    /**
     * Preopen Extended
     */
    PREOPEN_EXTENDED((short) 4),

    /**
     * Price Discovery
     */
    PRICE_DISCOVERY((short) 6);

    private static final TradingStatus[] VALUES = values();

    private final short wire;

    TradingStatus(short wire) {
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
    public static TradingStatus get(short wire) {
        for (TradingStatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
