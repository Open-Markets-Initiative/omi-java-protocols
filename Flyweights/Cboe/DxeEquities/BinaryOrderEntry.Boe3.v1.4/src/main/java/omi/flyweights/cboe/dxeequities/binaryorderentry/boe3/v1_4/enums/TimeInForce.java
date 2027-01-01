package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_4.enums;

/**
 * How long the order is in force
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY('0'),

    /**
     * GTC
     */
    GTC('1'),

    /**
     * At The Open
     */
    AT_THE_OPEN('2'),

    /**
     * Portion not filled immediately is cancelled
     */
    IOC('3'),

    /**
     * Expires at specified ExpireTime for a specific day
     */
    GTD('6'),

    /**
     * At The Close
     */
    AT_THE_CLOSE('7'),

    /**
     * Only valid for Periodic Auction or Closing Cross routing
     */
    GOOD_FOR_AUCTION('8');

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
