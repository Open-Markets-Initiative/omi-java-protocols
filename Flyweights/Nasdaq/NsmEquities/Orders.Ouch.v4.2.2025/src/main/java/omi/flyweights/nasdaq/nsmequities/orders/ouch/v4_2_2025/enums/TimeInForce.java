package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums;

/**
 * The number of seconds that this order should live before being automatically canceled. Special values for Time in Force are listed in Data Types above.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Immediate or cancel — If no match for the order is available at the moment the order is accepted, any unexecuted shares in the order are immediately canceled.
     */
    IMMEDIATE_OR_CANCEL(0x0L),

    /**
     * Market Hours — Indicates that the order should live until the market close on the primary market for the security
     */
    MARKET_HOURS(0x1869EL),

    /**
     * System Hours — Indicates that the order should live until the end of the NASDAQ trading day
     */
    SYSTEM_HOURS(0x1869FL),

    /**
     * Extended Trading Close – Indicates that the order should live until the conclusion of the Extended Trading Close for the security
     */
    EXTENDED_TRADING_CLOSE(0x1869CL);

    private static final TimeInForce[] VALUES = values();

    private final long wire;

    TimeInForce(long wire) {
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
    public static TimeInForce get(long wire) {
        for (TimeInForce value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
