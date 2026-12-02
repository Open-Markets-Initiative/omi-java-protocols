package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * Corresponds to TimeInForce (59) in Nasdaq FIX
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day (Market Hours)
     */
    DAY('0'),

    /**
     * IOC
     */
    IOC('3'),

    /**
     * GTX (Extended Hours)
     */
    GTX_EXTENDED_HOURS('5'),

    /**
     * GTT (ExpireTime needs to be specified)
     */
    GTT('6'),

    /**
     * After hours
     */
    AFTER_HOURS('E');

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForce(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TimeInForce get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
