package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums;

/**
 * Indicates the order's time in force (e.g. GTC)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * A day order is valid until the end of the trading day
     */
    DAY((short) 1),

    /**
     * A GTC order is good till canceled
     */
    GTC((short) 2),

    /**
     * An Immediate or Cancel order must be filled immediately or canceled
     */
    IOC((short) 3),

    /**
     * A Fill or Kill order must be immediately fully filled or canceled
     */
    FOK((short) 4),

    /**
     * Valid For Auction
     */
    VFA((short) 5),

    /**
     * A Good Till Date order must be filled before timestamp provided in `Expire` field or canceled
     */
    GTD((short) 6),

    /**
     * Valid For Closing
     */
    VFC((short) 7),

    /**
     * A Good Till Time order must be filled before timestamp provided in `Expire` field or canceled within the day of submission
     */
    GTT((short) 8);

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
