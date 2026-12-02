package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * Time in force
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day Default
     */
    DAY_DEFAULT('0'),

    /**
     * Gtc Good Till Cancel
     */
    GTC_GOOD_TILL_CANCEL('1'),

    /**
     * portion not filled immediately is cancelled.
     */
    IOC('3'),

    /**
     * an IOC where the entire size must be filled immediately, otherwise the order will be cancelled back.
     */
    FOK('4'),

    /**
     * Expires at the specified ExpireTime or end of day, or ExpireDate for multi-day orders.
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
