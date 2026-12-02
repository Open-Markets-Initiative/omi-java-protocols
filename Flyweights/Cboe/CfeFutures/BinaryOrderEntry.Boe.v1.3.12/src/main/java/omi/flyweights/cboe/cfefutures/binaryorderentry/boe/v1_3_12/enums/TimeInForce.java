package omi.flyweights.cboe.cfefutures.binaryorderentry.boe.v1_3_12.enums;

/**
 * Defines the TimeInForce values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day (Expires at the end of the business day.)
     */
    DAY('0'),

    /**
     * GTC (Good ‘till Cancel. Order remains until cancelled or contract expires).
     */
    GTC('1'),

    /**
     * IOC (Portion not filled immediately is cancelled. Market orders are implicitly IOC.)
     */
    IOC('3'),

    /**
     * FOK (An IOC where the entire size must be filled, else the order will be cancelled back)
     */
    FOK('4'),

    /**
     * GTD (Good ‘till Date-Time Expires at the date-time specified in the ExpireTime field).
     */
    GTD('6');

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
