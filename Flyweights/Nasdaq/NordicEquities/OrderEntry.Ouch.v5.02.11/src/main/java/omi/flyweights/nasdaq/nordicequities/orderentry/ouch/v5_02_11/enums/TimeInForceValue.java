package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * How long the order remains live
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForceValue {

    /**
     * Day
     */
    DAY('0'),

    /**
     * Gtc Good Till Cancelled
     */
    GTC_GOOD_TILL_CANCELLED('1'),

    /**
     * Ioc Immediate Or Cancel
     */
    IOC_IMMEDIATE_OR_CANCEL('3'),

    /**
     * Gtt Good Till Time
     */
    GTT_GOOD_TILL_TIME('6'),

    /**
     * Gfa Good For Auction
     */
    GFA_GOOD_FOR_AUCTION('B');

    private static final TimeInForceValue[] BY_WIRE = new TimeInForceValue[256];

    static {
        for (TimeInForceValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForceValue(char wire) {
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
    public static TimeInForceValue get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
