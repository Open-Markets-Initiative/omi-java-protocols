package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * TimeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * GoodTillCancel
     */
    GOOD_TILL_CANCEL('1'),

    /**
     * ImmediateOrCancel
     */
    IMMEDIATE_OR_CANCEL('3'),

    /**
     * FillOrKill
     */
    FILL_OR_KILL('4'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * TimeInForce
     */
    NO_VALUE('0');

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
