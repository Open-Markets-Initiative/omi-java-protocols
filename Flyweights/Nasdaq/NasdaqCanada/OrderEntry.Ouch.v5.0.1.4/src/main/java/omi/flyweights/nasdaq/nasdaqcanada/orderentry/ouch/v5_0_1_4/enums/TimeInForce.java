package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * 0 = Day; 3 = Immediate or Cancel; 6 = Good Till Date (GTD), must be used with ExpireTime; 8 = Stream Or Kill (SOK), CXD PureStream only; P = Post-Only Order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day
     */
    DAY('0'),

    /**
     * Immediate or Cancel. As much of the order as possible must be executed immediately. Any part of the order that is not executed immediately gets canceled.
     */
    IMMEDIATE_OR_CANCEL('3'),

    /**
     * Good Till Date (GTD). Date must be today's trading date. This field must be used in conjunction with ExpireTime.
     */
    GOOD_TILL_DATE('6'),

    /**
     * Stream Or Kill (SOK). Order is paired in a stream immediately or is cancelled. (CXD PureStream only)
     */
    STREAM_OR_KILL('8'),

    /**
     * Post-Only Order
     */
    POST_ONLY_ORDER('P');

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
