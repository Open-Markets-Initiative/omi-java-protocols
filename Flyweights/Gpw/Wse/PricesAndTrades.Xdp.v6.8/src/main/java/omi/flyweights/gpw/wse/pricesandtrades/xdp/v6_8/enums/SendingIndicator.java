package omi.flyweights.gpw.wse.pricesandtrades.xdp.v6_8.enums;

/**
 * Indicates the "sending mode"
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum SendingIndicator {

    /**
     * Real Time Not Used For Wse
     */
    REAL_TIME_NOT_USED_FOR_WSE(1),

    /**
     * Batch Mode
     */
    BATCH_MODE(2);

    private static final SendingIndicator[] VALUES = values();

    private final int wire;

    SendingIndicator(int wire) {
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
    public static SendingIndicator get(int wire) {
        for (SendingIndicator value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
