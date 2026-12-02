package omi.flyweights.odx.odxequities.pts.ouch.v1_0.enums;

/**
 * Specifies how long the order remains in effect
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Immediate
     */
    IMMEDIATE(0x0L),

    /**
     * Day
     */
    DAY(0x1869FL);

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
