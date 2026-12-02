package omi.flyweights.eurex.t7.xti.fbe.v11_0.enums;

/**
 * Defines the TimeInForce values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Day (GFD)
     */
    DAY((short) 0),

    /**
     * Good Till Cancelled (GTC) - Standard Orders only
     */
    GTC((short) 1),

    /**
     * Immediate or Cancel (IOC)
     */
    IOC((short) 3),

    /**
     * Fill Or Kill (FOK)
     */
    FOK((short) 4),

    /**
     * Good Till Crossing (GTX)
     */
    GTX((short) 5),

    /**
     * Good Till Date (GTD) - Standard Orders only
     */
    GTD((short) 6),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TimeInForce(short wire) {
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
    public static TimeInForce get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
